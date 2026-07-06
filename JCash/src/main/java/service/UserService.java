package service;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserService {

    public boolean registerUser(
            String mobile,
            String pin,
            String fullName) {

        String sql =
                "INSERT INTO users " +
                        "(mobile_number,pin,full_name,balance) " +
                        "VALUES(?,?,?,0)";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, mobile);
            ps.setString(2, pin);
            ps.setString(3, fullName);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(
                    "Registration Failed!");

            return false;
        }
    }
}