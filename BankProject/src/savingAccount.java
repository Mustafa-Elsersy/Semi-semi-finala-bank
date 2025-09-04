public class savingAccount extends BankAccount {

    private final float interestRate = 0.12f;

    public savingAccount(double balance, String accountHolderName, String pinHash) {


        super(balance, accountHolderName, pinHash);
        addInterest();
    }


    @Override

    public double getBalance() {
        return interestRate * balance + balance;
    }


    public void addInterest() {

        balance += interestRate * balance;


    }


}
