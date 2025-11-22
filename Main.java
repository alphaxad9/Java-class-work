import java.util.HashMap;
import java.util.Scanner;

public class Main {
    private static Bank bank = new Bank("JavaBank");
    private static HashMap<String, Client> clients = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("🏦 Welcome to " + bank.getBankName() + "!");

        while (running) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    performTransaction("deposit");
                    break;
                case 3:
                    performTransaction("withdraw");
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    bank.displayAllAccounts();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    private static void createAccount() {
        System.out.print("Enter your full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter a client ID (e.g., C123): ");
        String clientId = scanner.nextLine().trim();

        if (clients.containsKey(clientId)) {
            System.out.println("Client ID already exists. Try logging in or use a different ID.");
            return;
        }

        Client client = new Client(name, clientId);
        clients.put(clientId, client);

        System.out.print("Choose account type - (1) Savings, (2) Checking: ");
        int accType = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter desired account number (e.g., A1001): ");
        String accNum = scanner.nextLine().trim();

        if (bank.findAccount(accNum) != null) {
            System.out.println("Account number already in use. Try a different one.");
            return;
        }

        Account account;
        if (accType == 1) {
            account = new SavingsAccount(accNum, client);
            System.out.println("Savings account created successfully!");
        } else if (accType == 2) {
            account = new CheckingAccount(accNum, client);
            System.out.println("Checking account created successfully!");
        } else {
            System.out.println("Invalid account type. Account not created.");
            return;
        }

        bank.addAccount(account);
        System.out.println("Welcome, " + name + "! Your account is ready.");
    }

    private static void performTransaction(String action) {
        System.out.print("Enter your account number: ");
        String accNum = scanner.nextLine().trim();

        Account account = bank.findAccount(accNum);
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter amount: $");
        double amount = scanner.nextDouble();
        scanner.nextLine(); 

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        if ("deposit".equals(action)) {
            account.deposit(amount);
        } else if ("withdraw".equals(action)) {
            account.withdraw(amount);
        }

        System.out.println("Current balance: $" + String.format("%.2f", account.getBalance()));
    }

    private static void checkBalance() {
        System.out.print("Enter your account number: ");
        String accNum = scanner.nextLine().trim();

        Account account = bank.findAccount(accNum);
        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Account: " + accNum);
            System.out.println("Type: " + account.getAccountType());
            System.out.println("Owner: " + account.owner.getName());
            System.out.println("Balance: $" + String.format("%.2f", account.getBalance()));
        }
    }
}