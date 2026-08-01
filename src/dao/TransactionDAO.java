package dao;

import model.Transaction;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // Save transaction
    public boolean saveTransaction(Transaction txn) {

        String sql = "INSERT INTO transactions(account_id, type, amount, txn_date) VALUES (?, ?, ?, CURRENT_TIMESTAMP)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, txn.getAccountId());
            ps.setString(2, txn.getType());
            ps.setDouble(3, txn.getAmount());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

    // Get last 10 transactions
    public List<Transaction> getLast10(int accountId) {

        List<Transaction> list = new ArrayList<>();

        String sql = "SELECT * FROM transactions WHERE account_id = ? ORDER BY txn_date DESC LIMIT 10";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Transaction txn = new Transaction(
                        rs.getInt("account_id"),
                        rs.getString("type"),
                        rs.getDouble("amount")
                );

                list.add(txn);
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return list;
    }
}