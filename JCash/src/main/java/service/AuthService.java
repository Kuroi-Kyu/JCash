package service;

import model.User;
import util.DBConnection;
import java.sql.*;

public class AuthService {

    public User login(
            String mobile,
            String pin) {

        String sql =
                "SELECT * FROM users " +
                        "WHERE mobile_number=?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, mobile);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                if (pin.equals(
                        rs.getString("pin"))) {

                    return new User(
                            rs.getLong("id"),
                            rs.getString("mobile_number"),
                            rs.getString("pin"),
                            rs.getString("full_name"),
                            rs.getDouble("balance")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}