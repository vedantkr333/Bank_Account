import java.util.ArrayList;
import java.util.Scanner;

class Account {
    private String accountNumber;
    private String owner;
    private double balance;
    private ArrayList<String> transactionHistory;

    public Account(String accountNumber, String owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created for " + owner);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: $" + amount);
        System.out.println("Deposited $" + amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (balance >= amount) {
            balance -= amount;
            transactionHistory.add("Withdrew: $" + amount);
            System.out.println("Withdrew $" + amount);
        } else {
            System.out.println("Insufficient balance");
            transactionHistory.add("Failed withdrawal attempt: $" + amount + " (Insufficient balance)");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void printTransactionHistory() {
        System.out.println("Transaction History for " + owner + ":");
        for (String transaction : transactionHistory) {
            System.out.println("- " + transaction);
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountDetails() {
        return "Account: " + accountNumber + ", Owner: " + owner + ", Balance: $" + balance;
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        boolean exit = false;
        while (!exit) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Create account");
            System.out.println("2. Access account");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int mainChoice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (mainChoice) {
                case 1:
                    System.out.print("Enter new account number: ");
                    String accNum = scanner.nextLine();

                    System.out.print("Enter account holder name: ");
                    String accOwner = scanner.nextLine();

                    Account newAccount = new Account(accNum, accOwner);
                    accounts.add(newAccount);
                    System.out.println("Account created successfully!");
                    break;

                case 2:
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts available. Please create one first.");
                        break;
                    }

                    System.out.println("Enter account number to access:");
                    String searchAccNum = scanner.nextLine();

                    Account selectedAccount = null;
                    for (Account acc : accounts) {
                        if (acc.getAccountNumber().equals(searchAccNum)) {
                            selectedAccount = acc;
                            break;
                        }
                    }

                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    boolean inAccountMenu = true;
                    while (inAccountMenu) {
                        System.out.println("\nAccount Menu for " + selectedAccount.getAccountDetails());
                        System.out.println("1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Check Balance");
                        System.out.println("4. Show Transaction History");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Enter choice: ");

                        int accChoice = scanner.nextInt();

                        switch (accChoice) {
                            case 1:
                                System.out.print("Enter amount to deposit: ");
                                double depositAmount = scanner.nextDouble();
                                selectedAccount.deposit(depositAmount);
                                break;

                            case 2:
                                System.out.print("Enter amount to withdraw: ");
                                double withdrawAmount = scanner.nextDouble();
                                selectedAccount.withdraw(withdrawAmount);
                                break;

                            case 3:
                                System.out.println("Current Balance: $" + selectedAccount.getBalance());
                                break;

                            case 4:
                                selectedAccount.printTransactionHistory();
                                break;

                            case 5:
                                inAccountMenu = false;
                                break;

                            default:
                                System.out.println("Invalid choice, try again.");
                        }
                        scanner.nextLine(); // consume newline
                    }

                    break;

                case 3:
                    exit = true;
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
        scanner.close();
    }
}
