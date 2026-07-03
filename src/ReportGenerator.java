import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class ReportGenerator {

    private ArrayList<Transaction> transactions;

    public ReportGenerator(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }

    // Monthly summary (income, expenses, balance)
    public void monthlySummary(int year, int month) {

        double income = 0;
        double expenses = 0;

        for (Transaction t : transactions) {

            if (t.getDate().getYear() == year &&
                    t.getDate().getMonthValue() == month) {

                if (t.getAmount() > 0) {
                    income += t.getAmount();
                } else {
                    expenses += Math.abs(t.getAmount());
                }
            }
        }

        double balance = income - expenses;

        System.out.println("\n===== MONTHLY SUMMARY =====");
        System.out.println("Month: " + Month.of(month) + " " + year);
        System.out.println("Total Income: " + income);
        System.out.println("Total Expenses: " + expenses);
        System.out.println("Balance: " + balance);
    }

    // Category breakdown (how much spent per category)
    public void categoryBreakdown() {

        HashMap<Category, Double> map = new HashMap<>();

        for (Transaction t : transactions) {

            if (t.getAmount() < 0) {

                map.put(
                        t.getCategory(),
                        map.getOrDefault(t.getCategory(), 0.0) + Math.abs(t.getAmount())
                );
            }
        }

        System.out.println("\n===== CATEGORY BREAKDOWN =====");

        for (Category c : map.keySet()) {
            System.out.println(c + " : " + map.get(c));
        }
    }

    // Simple financial health check
    public void financialHealthCheck() {

        double income = 0;
        double expenses = 0;

        for (Transaction t : transactions) {

            if (t.getAmount() > 0) {
                income += t.getAmount();
            } else {
                expenses += Math.abs(t.getAmount());
            }
        }

        System.out.println("\n===== FINANCIAL HEALTH =====");

        if (income == 0) {
            System.out.println("No income recorded yet.");
            return;
        }

        double ratio = expenses / income;

        System.out.println("Expense/Income Ratio: " + String.format("%.2f", ratio));

        if (ratio < 0.5) {
            System.out.println("Status: Excellent financial control 💚");
        } else if (ratio < 0.8) {
            System.out.println("Status: Moderate spending ⚠️");
        } else if (ratio <= 1) {
            System.out.println("Status: High spending - be careful 🚨");
        } else {
            System.out.println("Status: Overspending detected ❌");
        }
    }
}