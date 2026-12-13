import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

abstract class Account {
    private final String accountNumber;
    private final String holderName;
    protected double balance;

    Account(String accountNumber, String holderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = Math.max(0.0, initialBalance);
    }

    String getAccountNumber() {
        return accountNumber;
    }

    String getHolderName() {
        return holderName;
    }

    double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited Rs.%.2f | New Balance: Rs.%.2f%n", amount, balance);
    }

    abstract void withdraw(double amount);

    void display() {
        System.out.printf("Acc No: %s | Holder: %s | Balance: Rs.%.2f%n",
                accountNumber, holderName, balance);
    }
}

class SavingsAccount extends Account {
    SavingsAccount(String accountNumber, String holderName, double initialBalance) {
        super(accountNumber, holderName, initialBalance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        balance -= amount;
        System.out.printf("Withdrew Rs.%.2f | Remaining Balance: Rs.%.2f%n", amount, balance);
    }
}

public class Main {
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Account> accounts = new HashMap<>();
        boolean running = true;

        while (running) {
            System.out.println("\n=== BANKING SYSTEM ===");
            System.out.println("1. Create Account  2. Deposit  3. Withdraw  4. Check Details  5. Exit");
            int choice = readInt(sc, "Enter choice: ");

            switch (choice) {
                case 1: {
                    System.out.print("Account Number: ");
                    String accNo = sc.nextLine().trim();
                    if (accNo.isEmpty() || accounts.containsKey(accNo)) {
                        System.out.println("Invalid or duplicate account number.");
                        break;
                    }
                    System.out.print("Holder Name: ");
                    String name = sc.nextLine().trim();
                    double initial = readDouble(sc, "Initial Deposit: ");
                    if (initial < 0) {
                        System.out.println("Initial deposit cannot be negative.");
                        break;
                    }
                    accounts.put(accNo, new SavingsAccount(accNo, name, initial));
                    System.out.println("Account created successfully.");
                    break;
                }
                case 2: {
                    System.out.print("Account Number: ");
                    Account acc = accounts.get(sc.nextLine().trim());
                    if (acc == null) {
                        System.out.println("Account not found.");
                    } else {
                        acc.deposit(readDouble(sc, "Deposit Amount: "));
                    }
                    break;
                }
                case 3: {
                    System.out.print("Account Number: ");
                    Account acc = accounts.get(sc.nextLine().trim());
                    if (acc == null) {
                        System.out.println("Account not found.");
                    } else {
                        acc.withdraw(readDouble(sc, "Withdraw Amount: "));
                    }
                    break;
                }
                case 4:
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts available.");
                    } else {
                        for (Account acc : accounts.values()) {
                            acc.display();
                        }
                    }
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
