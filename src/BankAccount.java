public class BankAccount {

    // Instance variables (encapsulation)
    private String accountHolder;
    private String accountNumber;
    private double balance;

    // Protected variable (Part 3)
    protected String accountStatus;

    // Constants (Part 3)
    private static final double WITHDRAW_LIMIT = 1000.0;
    private static final double OVERDRAFT_FEE = 10.0;

    // Constructor
    public BankAccount(String accountHolder, String accountNumber, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
        this.accountStatus = "Active";
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw
    public void withdraw(double amount) {

        if (amount > WITHDRAW_LIMIT) {
            System.out.println("Withdrawal limit exceeded.");
            return;
        }

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    // Print details
    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: $" + balance);
    }

    // Part 3 – freeze account
    public void freezeAccount() {
        accountStatus = "Frozen";
    }
}
