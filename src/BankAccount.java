import java.util.UUID;

public class BankAccount {
    protected String firstName;
    protected String lastName;
    // making this a UUID because it's a more fitting type for an ID as opposed to int
    // which was mentioned in the assignment details. Hopefully that is okay!
    protected UUID accountId;
    protected double balance;

    public BankAccount(String firstName,  String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountId = UUID.randomUUID();
        this.balance = 0; // initialize balance to 0
    }

    // accepts a double value to add to the balance
    // does not accept any value less than 0 since it is not realistic to deposit a negative amount
    public boolean deposit(double amount) {
        if(amount < 0) {
            System.out.println("You can not deposit negative amount");
            return false;
        }
        this.balance += amount;
        displayBalance(TransactionType.DEPOSIT, amount);
        return true;
    }

    // accepts a double value to subtract from the balance
    // does not accept any value less than 0 since it is not realistic to withdraw a negative amount
    public boolean withdrawal(double amount) {
        System.out.println("Attempting to withdraw " + amount + " from your balance of " + balance);
        if(amount < 0) {
            System.out.println("You can not withdraw negative amount");
            return false;
        }
        if(amount > balance) {
            System.out.println("Attempting to withdraw " + amount + " from your balance of " + balance + " will result in an overdraft. You are not allowed to overdraft your account. Please open a checking account for that feature.");
            return false;
        }
        this.balance -= amount;
        displayBalance(TransactionType.WITHDRAW, amount);
        return true;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public UUID getAccountId() {
        return accountId;
    }

    // I added the setter for the accountId per the assignments request
    // however, I don't necessarily think having a setter for Id properties makes sense.
    // Id properties are typically not modifiable properties.
    public void setAccountId(UUID accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public String accountSummaryData(){
        return String.format(
                "%-12s %-12s %-36s $%10.2f%s",
                firstName,
                lastName,
                accountId,
                balance,
                extraTableData()
        );
    }

    public String accountSummaryHeader() {
        return String.format(
                "%-12s %-12s %-36s %11s%s%n%s",
                "First Name",
                "Last Name",
                "Account ID",
                "Balance",
                extraHeader(),
                "----------------------------------------------------------"
        );
    }

    public void displayAccountSummary(){
        System.out.println(accountSummaryHeader());
        System.out.println(accountSummaryData());
    }

    // placeholder for the additional property to display from the subclasses
    protected String extraTableData(){
        return ""; // default is nothing in the bank account super class
    }

    // placeholder for the additional property header to display from the subclasses
    protected String extraHeader() {
        return ""; // default is nothing
    }

    // method that handles determining what output to display to the user based on transaction type
    // (i.e Withdraw or deposit)
    public void displayBalance(TransactionType type, double amount) {
        switch (type) {
            case WITHDRAW:
            {
                System.out.println("You have successfully withdrew $" + amount);
                System.out.println("You have a new balance of $" + balance);
            }
            break;
            case DEPOSIT:
            {
                System.out.println("You have successfully deposited $" + amount);
                System.out.println("You have a new balance of $" + balance);
            }
        }

    }

}
