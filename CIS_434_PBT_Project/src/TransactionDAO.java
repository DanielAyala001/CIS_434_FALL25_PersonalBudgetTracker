import java.sql.*;
import java.util.ArrayList;

public class TransactionDAO {

    private final String URL =
            "jdbc:sqlserver://DESKTOP-8LVKH0L:1433;databaseName=PBT_DB;encrypt=false;integratedSecurity=true;";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public void addTransaction(Transaction t) {
        String sql = "INSERT INTO transactions (date, category, type, amount) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, t.getDate());
            stmt.setString(2, t.getCategory());
            stmt.setString(3, t.getType());
            stmt.setDouble(4, t.getAmount());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY date";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Transaction t = new Transaction(
                        rs.getInt("transactionID"),
                        rs.getString("date"),
                        rs.getString("category"),
                        rs.getString("type"),
                        rs.getDouble("amount")
                );
                list.add(t);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        return list;
    }

    // NEW: Generate monthly summary
    public void generateMonthlySummary(String month) {
        String sql =
                "SELECT " +
                "SUM(CASE WHEN type = 'income' THEN amount ELSE 0 END) AS totalIncome, " +
                "SUM(CASE WHEN type = 'expense' THEN amount ELSE 0 END) AS totalExpense " +
                "FROM transactions WHERE date LIKE ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, month + "%");

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                double income = rs.getDouble("totalIncome");
                double expense = rs.getDouble("totalExpense");
                double net = income - expense;

                System.out.println("\n=== Monthly Summary for " + month + " ===");
                System.out.println("Total Income:  $" + income);
                System.out.println("Total Expenses $" + expense);
                System.out.println("Net Balance:   $" + net);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // NEW: Delete transaction
    public void deleteTransaction(int id) {
        String sql = "DELETE FROM transactions WHERE transactionID = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Transaction deleted successfully.");
            } else {
                System.out.println("Transaction ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
