import java.util.*;

public class ATMInterface {
    private static final Scanner scanner = new Scanner(System.in);
    private static final String USER_ID = "user123";
    private static final String USER_PIN = "4321";

    private double balance = 1000.0;
    private List<String> transactions = new ArrayList<>();

    public static void main(String[] args) {
        ATMInterface atm = new ATMInterface();
        if (atm.login()) {
            atm.menu();
        } else {
            System.out.println("Authentication failed. Exiting.");
        }
    }

    private boolean login() {
        System.out.println("=== ATM Login ===");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter User ID: ");
            String inputId = scanner.nextLine();
            System.out.print("Enter PIN: ");
            String inputPin = scanner.nextLine();
            if (USER_ID.equals(inputId) && USER_PIN.equals(inputPin)) {
                System.out.println("Login successful!\n");
                return true;
            } else {
                System.out.println("Invalid ID or PIN, try again.");
            }
        }
        return false;
    }

    private void menu() {
        int choice;
        do {
            System.out.println("\n=== ATM Menu ===");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: viewBalance(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: transfer(); break;
                case 5: showTransactionHistory(); break;
                case 6: System.out.println("Thank you for using the ATM. Goodbye!"); break;
                default: System.out.println("Invalid option. Try again.");
            }

        } while (choice != 6);
    }

    private void viewBalance() {
        System.out.printf("Your balance is: $%.2f%n", balance);
    }

    private void deposit() {
        System.out.print("Enter deposit amount: ");
        double amount = Double.parseDouble(scanner.nextLine());
        if (amount > 0) {
            balance += amount;
            transactions.add(String.format("Deposited: $%.2f", amount));
            System.out.println("Deposit successful.");
            viewBalance();
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    private void withdraw() {
        System.out.print("Enter withdrawal amount: ");
        double amount = Double.parseDouble(scanner.nextLine());
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add(String.format("Withdrew: $%.2f", amount));
            System.out.println("Withdrawal successful.");
            viewBalance();
        } else {
            System.out.println("Invalid amount or insufficient balance.");
        }
    }

    private void transfer() {
        System.out.print("Enter recipient account number: ");
        String recipient = scanner.nextLine();
        System.out.print("Enter transfer amount: ");
        double amount = Double.parseDouble(scanner.nextLine());
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add(String.format("Transferred: $%.2f to %s", amount, recipient));
            System.out.println("Transfer successful.");
            viewBalance();
        } else {
            System.out.println("Invalid amount or insufficient balance.");
        }
    }

    private void showTransactionHistory() {
        System.out.println("=== Transaction History ===");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (String transaction : transactions) {
                System.out.println(transaction);
            }
        }
    }
}
