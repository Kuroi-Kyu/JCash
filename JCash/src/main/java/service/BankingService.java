package service;

import model.User;
import util.DBConnection;
import java.sql.*;

public class BankingService {

    public void checkBalance(User user) {

        System.out.println(
                "\nCurrent Balance: ₱"
                        + user.getBalance());
    }

    public void cashIn(
            User user,
            double amount) {

        if (amount <= 0) {
            System.out.println(
                    "Invalid amount.");
            return;
        }

        try (
                Connection con =
                        DBConnection.getConnection()
        ) {

            double newBalance =
                    user.getBalance() + amount;

            PreparedStatement ps =
                    con.prepareStatement(
                            "UPDATE users " +
                                    "SET balance=? " +
                                    "WHERE id=?");

            ps.setDouble(1, newBalance);
            ps.setLong(2, user.getId());

            ps.executeUpdate();

            user.setBalance(newBalance);

            addTransaction(
                    user.getId(),
                    "CASH IN",
                    amount,
                    "Cash In Funds");

            System.out.println(
                    "Cash In Successful!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void transfer(
            User sender,
            String receiverMobile,
            double amount) {

        if (amount <= 0) {
            System.out.println(
                    "Invalid amount.");
            return;
        }

        if (sender.getBalance() < amount) {
            System.out.println(
                    "Insufficient balance.");
            return;
        }

        try (
                Connection con =
                        DBConnection.getConnection()
        ) {

            con.setAutoCommit(false);

            PreparedStatement find =
                    con.prepareStatement(
                            "SELECT * FROM users " +
                                    "WHERE mobile_number=?");

            find.setString(1,
                    receiverMobile);

            ResultSet rs =
                    find.executeQuery();

            if (!rs.next()) {

                System.out.println(
                        "Receiver not found.");

                return;
            }

            long receiverId =
                    rs.getLong("id");

            double receiverBalance =
                    rs.getDouble("balance");

            PreparedStatement senderUpdate =
                    con.prepareStatement(
                            "UPDATE users " +
                                    "SET balance=? " +
                                    "WHERE id=?");

            senderUpdate.setDouble(
                    1,
                    sender.getBalance() - amount);

            senderUpdate.setLong(
                    2,
                    sender.getId());

            senderUpdate.executeUpdate();

            PreparedStatement receiverUpdate =
                    con.prepareStatement(
                            "UPDATE users " +
                                    "SET balance=? " +
                                    "WHERE id=?");

            receiverUpdate.setDouble(
                    1,
                    receiverBalance + amount);

            receiverUpdate.setLong(
                    2,
                    receiverId);

            receiverUpdate.executeUpdate();

            con.commit();

            sender.setBalance(
                    sender.getBalance() - amount);

            addTransaction(
                    sender.getId(),
                    "TRANSFER",
                    amount,
                    "Transfer to "
                            + receiverMobile);

            System.out.println(
                    "Transfer Successful.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addTransaction(
            long userId,
            String type,
            double amount,
            String details) {

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(
                                "INSERT INTO transactions " +
                                        "(user_id,transaction_type,amount,details) " +
                                        "VALUES(?,?,?,?)")
        ) {

            ps.setLong(1, userId);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.setString(4, details);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTransactions(
            long userId) {

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(
                                "SELECT * FROM transactions " +
                                        "WHERE user_id=?")
        ) {

            ps.setLong(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString(
                                "transaction_type")
                                + " | "
                                + rs.getDouble(
                                "amount")
                                + " | "
                                + rs.getString(
                                "details")
                                + " | "
                                + rs.getTimestamp(
                                "transaction_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}