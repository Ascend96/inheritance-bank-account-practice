import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankAccountGUI {

    private BankAccount account;

    private JFrame frame;
    private JTextField depositField;
    private JTextField withdrawField;
    private JTextField setBalanceField;
    private JTextArea accountDisplay;

    public BankAccountGUI(BankAccount account) {
        this.account = account;
        createAndShowGUI();
    }

    private void createAndShowGUI() {
        frame = new JFrame("Bank Account GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout(10, 10));

        // Panel for inputs
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 3, 5, 5));

        // deposit
        inputPanel.add(new JLabel("Deposit Amount:"));
        depositField = new JTextField();
        inputPanel.add(depositField);
        JButton depositButton = new JButton("Deposit");
        inputPanel.add(depositButton);

        // withdraw
        inputPanel.add(new JLabel("Withdraw Amount:"));
        withdrawField = new JTextField();
        inputPanel.add(withdrawField);
        JButton withdrawButton = new JButton("Withdraw");
        inputPanel.add(withdrawButton);

        // set balance
        inputPanel.add(new JLabel("Set Balance:"));
        setBalanceField = new JTextField();
        inputPanel.add(setBalanceField);
        JButton setBalanceButton = new JButton("Set Balance");
        inputPanel.add(setBalanceButton);

        frame.add(inputPanel, BorderLayout.NORTH);

        // area for displaying account info
        accountDisplay = new JTextArea();
        accountDisplay.setEditable(false);
        accountDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));
        frame.add(new JScrollPane(accountDisplay), BorderLayout.CENTER);

        // action listeners
        depositButton.addActionListener(e -> handleDeposit());
        withdrawButton.addActionListener(e -> handleWithdraw());
        setBalanceButton.addActionListener(e -> handleSetBalance());

        updateAccountDisplay();

        frame.setVisible(true);
    }

    // method handler for depositing into the bank account
    private void handleDeposit() {
        try {
            double amount = validateNonNegativeInput(depositField.getText());
            account.balance += amount;
            updateAccountDisplay();
            depositField.setText("");
        } catch (NumberFormatException ex) {
            showError("Invalid deposit amount!");
        }
        catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    // method handler for withdrawing from the bank account
    private void handleWithdraw() {
        try {
            double amount = validateNonNegativeInput(withdrawField.getText());
            var success = account.withdrawal(amount);
            if (!success) showError("Insufficient funds!");
            updateAccountDisplay();
            withdrawField.setText("");
        } catch (NumberFormatException ex) {
            showError("Invalid withdraw amount!");
        }
        catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    // method handler for setting the balance
    private void handleSetBalance() {
        try {
            double amount = Double.parseDouble(setBalanceField.getText());
            account.balance = amount;
            updateAccountDisplay();
            setBalanceField.setText("");
        } catch (NumberFormatException ex) {
            showError("Invalid balance amount!");
        }
    }

    // method for update details in the display pane
    private void updateAccountDisplay() {
        accountDisplay.setText(account.accountSummaryHeader() + "\n" + account.accountSummaryData());
    }

    // method for displaying error alert in the GUI
    private void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // validates that the input value is not negative because depositing or withdrawing a negative amount doesn't make sense
    private double validateNonNegativeInput(String input) {
        double value;

        try {
            value = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Input is not a valid number.");
        }

        if (value < 0) {
            throw new IllegalArgumentException("Input cannot be negative.");
        }

        return value;
    }
}
