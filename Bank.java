import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String bankName;
    private List<Account> accounts;

    public Bank(String name) {
        this.bankName = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }
    public String getBankName() {
    return bankName;
}
    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    public void displayAllAccounts() {
        System.out.println("\n=== " + bankName + " Accounts ===");
        for (Account acc : accounts) {
            System.out.println(acc.getAccountType() + " Account: " + acc.getAccountNumber() +
                    " | Balance: $" + acc.getBalance() +
                    " | Owner: " + acc.owner.getName());
        }
    }
}