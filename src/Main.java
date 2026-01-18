
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var bankAccount = new BankAccount("John", "Doe");
        var checkingAccount = new CheckingAccount("Jane", "Doe", 0.05);

        System.out.println("TESTING BANK ACCOUNT DISPLAY DATA STEP 1");
        System.out.println("-----------------------------------");
        bankAccount.displayAccountSummary();

        bankAccount.deposit(100.00);

        System.out.println("TESTING BANK ACCOUNT DISPLAY POST-DEPOSIT DATA STEP 2");
        System.out.println("-----------------------------------");
        bankAccount.displayAccountSummary();

        bankAccount.withdrawal(200.00);

        System.out.println("TESTING BANK ACCOUNT DISPLAY POST-FAILED-WITHDRAWAL DATA STEP 3");
        System.out.println("-----------------------------------");
        bankAccount.displayAccountSummary();

        bankAccount.withdrawal(50.00);

        System.out.println("TESTING BANK ACCOUNT DISPLAY POST-SUCCESSFUL-WITHDRAWAL DATA STEP 4");
        System.out.println("-----------------------------------");
        bankAccount.displayAccountSummary();

        System.out.println("=======================================================================");

        System.out.println("TESTING CHECKING ACCOUNT DISPLAY DATA STEP 1");
        System.out.println("-----------------------------------");
        checkingAccount.displayAccountSummary();

        checkingAccount.deposit(100.00);

        System.out.println("TESTING CHECKING ACCOUNT DISPLAY POST-DEPOSIT DATA STEP 2");
        System.out.println("-----------------------------------");
        checkingAccount.displayAccountSummary();

        checkingAccount.withdrawal(200.00);

        System.out.println("TESTING CHECKING ACCOUNT DISPLAY POST-OVERDRAFT-WITHDRAWAL DATA STEP 3");
        System.out.println("-----------------------------------");
        checkingAccount.displayAccountSummary();

        checkingAccount.setInterestRate(.10);

        System.out.println("TESTING CHECKING ACCOUNT DISPLAY UPDATED INTEREST RATE DATA STEP 3");
        System.out.println("-----------------------------------");
        checkingAccount.displayAccountSummary();
    }
}