package service;

import dao.TransactionDAO;
import model.Transaction;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BankService {

    private TransactionDAO txnDAO = new TransactionDAO();

    // Deposit
    public void deposit(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        if (updateBalance(accountId, amount)) {
            txnDAO.saveTransaction(new Transaction(accountId, "DEPOSIT", amount));
            System.out.println("Deposited Rs." + amount);
        }
    }

    // Withdraw
    public void withdraw(int accountId, double amount) {

        double balance = getBalance(accountId);

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        if (balance < amount) {
            System.out.println("Insufficient Balance.");
            return;
        }

        if (updateBalance(accountId, -amount)) {
            txnDAO.saveTransaction(new Transaction(accountId, "WITHDRAW", amount));
            System.out.println("Withdrawn Rs." + amount);
        }
    }

    // Transfer
    public void transfer(int fromId, int toId, double amount) {

        if (getBalance(fromId) < amount) {
            System.out.println("Insufficient Balance.");
            return;
        }

        updateBalance(fromId, -amount);
        txnDAO.saveTransaction(new Transaction(fromId, "TRANSFER-OUT", amount));

        updateBalance(toId, amount);
        txnDAO.saveTransaction(new Transaction(toId, "TRANSFER-IN", amount));

        System.out.println("Transferred Rs." + amount);
    }

    // Get Balance
    private double getBalance(int accountId) {

        String sql = "SELECT balance FROM accounts WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return 0;
    }

    // Update Balance
    private boolean updateBalance(int accountId, double amount) {

        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return false;
    }
}