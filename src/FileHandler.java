import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "transactions.txt";

    // SAVE transactions to file
    public static void saveTransactions(ArrayList<Transaction> transactions) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Transaction t : transactions) {

                String line = t.getDate() + "," +
                        t.getCategory() + "," +
                        t.getAmount() + "," +
                        t.getDescription();

                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // LOAD transactions from file
    public static ArrayList<Transaction> loadTransactions() {

        ArrayList<Transaction> transactions = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return transactions; // return empty list if no file yet
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                LocalDate date = LocalDate.parse(parts[0]);
                Category category = Category.valueOf(parts[1]);
                double amount = Double.parseDouble(parts[2]);
                String description = parts[3];

                Transaction transaction = new Transaction(amount, category, description, date);
                transactions.add(transaction);
            }

        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }

        return transactions;
    }
}