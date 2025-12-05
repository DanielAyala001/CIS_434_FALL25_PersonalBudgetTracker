import java.util.Scanner;

public class MainController {

    private TransactionDAO dao;
    private Scanner scanner;

    public MainController() {
        dao = new TransactionDAO();
        scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addTransaction();
                    break;
                case 2:
                    displayAllTransactions();
                    break;
                case 3:
                    generateMonthlySummary();
                    break;
                case 4:
                    deleteTransaction();
                    break;
                case 5:
                    running = false;
                    System.out.println("Program terminated.");
                    break;
                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Personal Budget Tracker ===");
        System.out.println("1. Add Transaction");
        System.out.println("2. View All Transactions");
        System.out.println("3. Generate Monthly Summary");
        System.out.println("4. Delete Transaction");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private void addTransaction() {
        System.out.print("Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        System.out.print("Category: ");
        String category = scanner.nextLine();

        System.out.print("Type (income/expense): ");
        String type = scanner.nextLine();

        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        Transaction t = new Transaction(date, category, type, amount);

        dao.addTransaction(t);
        System.out.println("Transaction added successfully.");
    }

    private void displayAllTransactions() {
        for (Transaction t : dao.getAllTransactions()) {
            System.out.println(t);
        }
    }

    private void generateMonthlySummary() {
        System.out.print("Enter month (YYYY-MM): ");
        String month = scanner.nextLine();

        dao.generateMonthlySummary(month);
    }

    private void deleteTransaction() {
        System.out.print("Enter Transaction ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        dao.deleteTransaction(id);
    }

    public static void main(String[] args) {
        new MainController().start();
    }
}
