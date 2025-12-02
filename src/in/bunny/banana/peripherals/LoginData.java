//package in.bunny.banana.peripherals;
///**
// * Basic class. To do: 
// * link against external database.
// * signup mechanism to create account. 
// * Encryption
// * Etc.
// * @author Marc Conrad
// *
// */
//public class LoginData {
//	/**
//	 * Returns true if passwd matches the username given.
//	 * @param username
//	 * @param passwd
//	 * @return
//	 */
//	boolean checkPassword(String username, String passwd) { 
//		if( username.equals("bunny") && passwd.equals("123123")) return true; 
//		return false; 
//		
//	}
//}



package in.bunny.banana.peripherals;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.bunny.banana.db.DBConnection;
import in.bunny.banana.security.HashedPassword;

public class LoginData {

    /**
     * Checks if username + password are valid.
     */
    public boolean checkPassword(String username, String password) {

        try (Connection conn = DBConnection.getConnection()) {

            String query = "SELECT password_hash, salt FROM users WHERE username = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String storedHash = rs.getString("password_hash");
                String storedSalt = rs.getString("salt");

                // Hash entered password using stored salt
                boolean match = HashedPassword.verifyPassword(password, storedHash, storedSalt);

                if (match) {
                    System.out.println("✅ Login successful for: " + username);
                    return true;
                } else {
                    System.out.println("❌ Wrong password for: " + username);
                    return false;
                }

            } else {
                System.out.println("❌ Username not found: " + username);
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
