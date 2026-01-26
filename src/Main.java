
public class Main {
    public static void main(String[] args) {
        BankAccount myAccount = new CheckingAccount("Jane", "Smith", 0.02);
        new BankAccountGUI(myAccount);
    }
}