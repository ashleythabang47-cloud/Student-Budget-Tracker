import java.time.LocalDate;
import java.util.Scanner;



public class BudgetApp {

    private static BudgetManager manager = new BudgetManager();
    private static Scanner scanner = new Scanner(System.in);
    private static ReportGenerator report;
    public static void main(String[] args) {

        boolean running = true;
        manager = new BudgetManager(); // FIRST create manager

        report = new ReportGenerator(manager.getTransactions()); // THEN report


        while (running) {

            System.out.println("\n===== STUDENT BUDGET TRACKER =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. Search by Category");
            System.out.println("5. View Summary");
            System.out.println("6. Exit");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    addIncome();
                    break;

                case 2:
                    addExpense();
                    break;

                case 3:
                    manager.viewTransactions();
                    break;

                case 4:
                    searchByCategory();
                    break;

                case 5:
                    viewSummary();
                    break;

                case 6:
                    running = false;
                    System.out.println("Exiting... Goodbye ");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Add Income (positive value)
    private static void addIncome() {

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        scanner.nextLine(); // clear buffer

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.println("Enter category (FOOD, TRANSPORT, DATA, RENT, OTHER): ");
        Category category = Category.valueOf(scanner.nextLine().toUpperCase());

        manager.addTransaction(amount, category, description, LocalDate.now());

        System.out.println("Income added successfully!");
    }

    // Add Expense (negative value)
    private static void addExpense() {

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        amount = -Math.abs(amount); // force negative

        scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.println("Enter category (FOOD, TRANSPORT, DATA, RENT, OTHER): ");
        Category category = Category.valueOf(scanner.nextLine().toUpperCase());

        manager.addTransaction(amount, category, description, LocalDate.now());

        System.out.println("Expense added successfully!");
    }

    // Search transactions
    private static void searchByCategory() {

        System.out.println("Enter category: ");
        Category category = Category.valueOf(scanner.nextLine().toUpperCase());

        manager.searchByCategory(category);
    }

    // Summary
    private static void viewSummary() {

        System.out.println("\n===== SUMMARY =====");
        System.out.println("Total Income: " + manager.getTotalIncome());
        System.out.println("Total Expenses: " + manager.getTotalExpenses());
        System.out.println("Balance: " + manager.getBalance());
    }
}