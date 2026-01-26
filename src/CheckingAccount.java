public class CheckingAccount extends BankAccount {
    private double interestRate;
    private static final double OVERDRAFT_FEE = 30.00;

    public CheckingAccount(String firstName, String lastName, double interestRate) {
        super(firstName, lastName);
        this.interestRate = interestRate;
    }

    // Opting to use an override as opposed to a new method (processWithdrawal) that just calls super.Withdraw because that way
    // the signature is the same regardless of type and truly embraces polymorphism as well as the LSP
    @Override
    public boolean withdrawal(double amount) {
        System.out.println("Attempting to withdraw " + amount + " from your balance of " + balance);
        // if the amount is greater than the balance, allow the withdrawal and charge them an overdraft fee
        // otherwise if not we can reuse the superclass withdrawal method
        if(amount > balance) {
            System.out.println("You have overdrafted your account! A " + OVERDRAFT_FEE + "$ fee will be charged.");
            balance -= (amount + OVERDRAFT_FEE);
            return true;
        } else{
            var result = super.withdrawal(amount);
            return result;
        }
    }

    // Getters and Setters to set interest rate/overdraft fee
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    protected String extraTableData() {
        return String.format(" %6.2f%%", interestRate * 100);
    }

    @Override
    protected String extraHeader(){
        return " Interest Rate";
    }
}
