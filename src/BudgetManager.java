import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;

public class BudgetManager {

    private ArrayList<Transaction> transactions;

    public BudgetManager() {
        transactions = new ArrayList<>();
        transactions = FileHandler.loadTransactions();
    }

    // Add a transaction
    public void addTransaction(double amount, Category category,
                               String description, LocalDate date) {

        Transaction transaction = new Transaction(amount, category, description, date);
        transactions.add(transaction);
    }

    // View all transactions
    public void viewTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n===== TRANSACTIONS =====");

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    // Search by category
    public void searchByCategory(Category category) {

        boolean found = false;

        System.out.println("\n===== " + category + " =====");

        for (Transaction transaction : transactions) {

            if (transaction.getCategory() == category) {
                System.out.println(transaction);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found.");
        }
    }

    // Total income
    public double getTotalIncome() {

        double total = 0;

        for (Transaction transaction : transactions) {

            if (transaction.getAmount() > 0) {
                total += transaction.getAmount();
            }
        }

        return total;
    }

    // Total expenses
    public double getTotalExpenses() {

        double total = 0;

        for (Transaction transaction : transactions) {

            if (transaction.getAmount() < 0) {
                total += Math.abs(transaction.getAmount());
            }
        }

        return total;
    }

    // Current balance
    public double getBalance() {

        return getTotalIncome() - getTotalExpenses();
    }

    // Allow other classes to access transactions
    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
    public void saveData() {
        FileHandler.saveTransactions(transactions);
    }
}