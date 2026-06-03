import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = null;
        int choice = 0;

        System.out.println("Banking System");

        while (choice != 6) {
            System.out.println();
            System.out.println("1. Create Account");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 6.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                if (account != null) {
                    System.out.println("An account already exists.");
                    continue;
                }

                System.out.print("Enter account holder name: ");
                String name = scanner.nextLine();

                if (name.trim().isEmpty()) {
                    System.out.println("Name cannot be empty.");
                    continue;
                }

                System.out.print("Enter starting balance: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid starting balance.");
                    scanner.nextLine();
                    continue;
                }

                double startingBalance = scanner.nextDouble();
                scanner.nextLine();

                if (startingBalance < 0) {
                    System.out.println("Starting balance cannot be negative.");
                    continue;
                }

                account = new BankAccount(name, startingBalance);
                System.out.println("Account created successfully.");
                System.out.println("Account number: " + account.getAccountNumber());
            } else if (choice == 2) {
                if (account == null) {
                    System.out.println("Please create an account first.");
                } else {
                    account.displayAccountDetails();
                }
            } else if (choice == 3) {
                if (account == null) {
                    System.out.println("Please create an account first.");
                    continue;
                }

                System.out.print("Enter deposit amount: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid deposit amount.");
                    scanner.nextLine();
                    continue;
                }

                double amount = scanner.nextDouble();
                scanner.nextLine();
                account.deposit(amount);
            } else if (choice == 4) {
                if (account == null) {
                    System.out.println("Please create an account first.");
                    continue;
                }

                System.out.print("Enter withdrawal amount: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid withdrawal amount.");
                    scanner.nextLine();
                    continue;
                }

                double amount = scanner.nextDouble();
                scanner.nextLine();
                account.withdraw(amount);
            } else if (choice == 5) {
                if (account == null) {
                    System.out.println("Please create an account first.");
                } else {
                    account.printTransactionHistory();
                }
            } else if (choice == 6) {
                System.out.println("Thank you for using the Banking System.");
            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}

class BankAccount {
    private static int nextAccountNumber = 1001;

    private final int accountNumber;
    private final String accountHolderName;
    private double balance;
    private final ArrayList<String> transactions;

    public BankAccount(String accountHolderName, double startingBalance) {
        this.accountNumber = nextAccountNumber;
        nextAccountNumber++;
        this.accountHolderName = accountHolderName;
        this.balance = startingBalance;
        this.transactions = new ArrayList<>();
        transactions.add(String.format("Account opened with balance: $%.2f", startingBalance));
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void displayAccountDetails() {
        System.out.println();
        System.out.println("Account Details");
        System.out.println("---------------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.printf("Current Balance: $%.2f%n", balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than 0.");
            return;
        }

        balance += amount;
        transactions.add(String.format("Deposited: $%.2f", amount));
        System.out.printf("Deposit successful. New balance: $%.2f%n", balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than 0.");
            return;
        }

        if (amount > balance) {
            System.out.println("Not enough balance.");
            return;
        }

        balance -= amount;
        transactions.add(String.format("Withdrew: $%.2f", amount));
        System.out.printf("Withdrawal successful. New balance: $%.2f%n", balance);
    }

    public void printTransactionHistory() {
        System.out.println();
        System.out.println("Transaction History");
        System.out.println("-------------------");

        for (int i = 0; i < transactions.size(); i++) {
            System.out.println((i + 1) + ". " + transactions.get(i));
        }
    }
}
