public class CheckingAccount extends Account {
    public CheckingAccount(String accountNumber, Client owner) {
        super(accountNumber, owner);
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }
}