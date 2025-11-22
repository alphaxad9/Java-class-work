public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 100.0;

    public SavingsAccount(String accountNumber, Client owner) {
        super(accountNumber, owner);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            super.withdraw(amount);
        } else {
            System.out.println("Withdrawal would drop balance below minimum ($" + MIN_BALANCE + ").");
        }
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}