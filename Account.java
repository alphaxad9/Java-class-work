public abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected Client owner;

    public Account(String accountNumber, Client owner) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.owner = owner;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    // Abstract method – forces subclasses to implement
    public abstract String getAccountType();
}