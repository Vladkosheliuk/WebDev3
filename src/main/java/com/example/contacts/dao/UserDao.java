package com.example.contacts.dao;

import com.example.contacts.model.User;
import com.example.contacts.utils.DBConnectionPool;

import java.sql.*;

public class UserDao {

    public boolean register(User user) {
        String sql = "INSERT INTO users(email, password_hash) VALUES (?, ?)";

        try (Connection conn = DBConnectionPool.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, user.getEmail());
            st.setString(2, user.getPassword());
            st.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public User login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email=? AND password_hash=?";

        try (Connection conn = DBConnectionPool.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, email);
            st.setString(2, password);

            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("email"),
                        rs.getString("password_hash")
                );
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
