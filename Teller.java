public class Teller {
    private String tellerId;
    private String name;

    public Teller(String name, String tellerId) {
        this.name = name;
        this.tellerId = tellerId;
    }

    public void openAccount(Client client, String accountNumber, String type) {
        Account account;
        if ("savings".equalsIgnoreCase(type)) {
            account = new SavingsAccount(accountNumber, client);
        } else {
            account = new CheckingAccount(accountNumber, client);
        }
        System.out.println(name + " opened a " + account.getAccountType() +
                " account for " + client.getName() + ". Account #: " + accountNumber);
    }

    public void processDeposit(Account account, double amount) {
        System.out.println("Teller " + name + " processing deposit...");
        account.deposit(amount);
    }

    public void processWithdrawal(Account account, double amount) {
        System.out.println("Teller " + name + " processing withdrawal...");
        account.withdraw(amount);
    }
}