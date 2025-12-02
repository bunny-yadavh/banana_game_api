package in.bunny.banana.peripherals;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.bunny.banana.db.DBConnection;
import in.bunny.banana.security.HashedPassword;

public class RegisterData {

    /**
     * Registers a new user:
     * - checks if username exists
     * - generates salt
     * - hashes password
     * - stores username + hash + salt
     */
    public boolean registerUser(String username, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return false;
            }

            // STEP 1: Check if username already exists
            String checkQuery = "SELECT username FROM users WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Username already in database
                rs.close();
                checkStmt.close();
                return false;
            }

            // STEP 2: Generate a unique salt for this user
            String salt = HashedPassword.generateSalt();

            // STEP 3: Hash the password using this salt
            String hashedPassword = HashedPassword.hashPassword(password, salt);

            // STEP 4: Insert into database
            String insertQuery =
                "INSERT INTO users(username, password_hash, salt) VALUES (?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
            insertStmt.setString(1, username);
            insertStmt.setString(2, hashedPassword);
            insertStmt.setString(3, salt);

            boolean success = insertStmt.executeUpdate() > 0;

            // Cleanup
            rs.close();
            checkStmt.close();
            insertStmt.close();

            return success;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
