import java.util.ArrayList;
import java.util.Scanner;

class Account {
    private int accountNumber;
    private String name;
    private double balance;

    public Account(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void display() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + name);
        System.out.println("Balance        : $" + balance);
        System.out.println("----------------------------");
    }
}

class Bank {
    ArrayList<Account> accounts = new ArrayList<>();
    private int nextAccountNumber = 1001;

    public void createAccount(String name, double initialDeposit) {
        Account account = new Account(nextAccountNumber, name, initialDeposit);
        accounts.add(account);
        System.out.println("Account Created Successfully.");
        System.out.println("Your Account Number is: " + nextAccountNumber);
        nextAccountNumber++;
    }

    public void deposit(int accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account Not Found.");
            return;
        }
        account.deposit(amount);
        System.out.println("Deposit Successful. New Balance: $" + account.getBalance());
    }

    public void withdraw(int accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account Not Found.");
            return;
        }
        if (account.withdraw(amount)) {
            System.out.println("Withdrawal Successful. New Balance: $" + account.getBalance());
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    public void checkBalance(int accountNumber) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account Not Found.");
            return;
        }
        System.out.println("Account Holder: " + account.getName());
        System.out.println("Current Balance: $" + account.getBalance());
    }

    public void transfer(int fromAccount, int toAccount, double amount) {
        Account from = findAccount(fromAccount);
        Account to = findAccount(toAccount);

        if (from == null || to == null) {
            System.out.println("One or Both Accounts Not Found.");
            return;
        }

        if (from.withdraw(amount)) {
            to.deposit(amount);
            System.out.println("Transfer Successful.");
            System.out.println("Transferred $" + amount + " from Account " + fromAccount + " to Account " + toAccount);
        } else {
            System.out.println("Insufficient Balance in Source Account.");
        }
    }

    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No Accounts Available.");
            return;
        }

        for (Account account : accounts) {
            account.display();
        }
    }

    private Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transfer Money");
            System.out.println("6. View All Accounts");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Deposit Amount: ");
                    double initialDeposit = sc.nextDouble();

                    bank.createAccount(name, initialDeposit);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int depAccount = sc.nextInt();

                    System.out.print("Enter Amount to Deposit: ");
                    double depAmount = sc.nextDouble();

                    bank.deposit(depAccount, depAmount);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int withAccount = sc.nextInt();

                    System.out.print("Enter Amount to Withdraw: ");
                    double withAmount = sc.nextDouble();

                    bank.withdraw(withAccount, withAmount);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    bank.checkBalance(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter Source Account Number: ");
                    int fromAccount = sc.nextInt();

                    System.out.print("Enter Destination Account Number: ");
                    int toAccount = sc.nextInt();

                    System.out.print("Enter Amount to Transfer: ");
                    double transferAmount = sc.nextDouble();

                    bank.transfer(fromAccount, toAccount, transferAmount);
                    break;

                case 6:
                    bank.viewAllAccounts();
                    break;

                case 7:
                    System.out.println("Thank You for Using the Banking System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice. Please Try Again.");
            }
        }
    }
}
