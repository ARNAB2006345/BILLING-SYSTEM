import java.sql.*;

public class DatabaseHandler {
    // 🔗 Database Connection Details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/billing_db";
    private static final String USER = "root"; // CHANGE THIS TO YOUR MYSQL USERNAME
    private static final String PASS = "your_password"; // CHANGE THIS TO YOUR MYSQL PASSWORD

    /**
     * Establishes a connection to the MySQL database.
     */
    private Connection getConnection() throws SQLException {
        try {
            // Ensure the JDBC driver is loaded
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found.");
            throw new SQLException(e);
        }
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    /**
     * Saves a new transaction record to the database.
     */
    public boolean saveTransaction(String items, double total) {
        String sql = "INSERT INTO transactions (items_purchased, total_amount) VALUES (?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, items);
            pstmt.setDouble(2, total);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Database Error saving transaction: " + e.getMessage());
            return false;
        }
    }
}