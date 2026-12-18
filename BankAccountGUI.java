import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankAccountGUI extends JFrame implements ActionListener {

private CheckingAccount account = new CheckingAccount();

private JPanel panel;
private JTextField amountField;
private JLabel balanceLabel;

private JButton setBalanceButton;
private JButton showBalanceButton;
private JButton depositButton;
private JButton withdrawButton;
private JButton exitButton;

private boolean balanceInitialized = false;

public BankAccountGUI() {
    setTitle("Bank Application");
    setSize(450, 300);
    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    setLocationRelativeTo(null);

    panel = new JPanel();
    panel.setLayout(new GridLayout(5, 2, 10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

    amountField = new JTextField();
    balanceLabel = new JLabel("Balance: $0.00");

    setBalanceButton = new JButton("Set Balance");
    showBalanceButton = new JButton("Show Balance");
    depositButton = new JButton("Deposit");
    withdrawButton = new JButton("Withdraw");
    exitButton = new JButton("Exit");

    panel.add(new JLabel("Enter Amount:"));
    panel.add(amountField);

    panel.add(setBalanceButton);
    panel.add(showBalanceButton);

    panel.add(depositButton);
    panel.add(withdrawButton);

    panel.add(balanceLabel);
    panel.add(new JLabel(""));

    panel.add(exitButton);

    setBalanceButton.addActionListener(this);
    showBalanceButton.addActionListener(this);

    depositButton.addActionListener(this);
    withdrawButton.addActionListener(this);

    exitButton.addActionListener(this);

    addWindowListener(new WindowAdapter(){

        @Override 
        public void windowClosing(WindowEvent e) {
            exitApplication();
        }
    });

    add(panel);
    setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == showBalanceButton) {
            updateBalanceLabel();
            return;
        }

        if (e.getSource() == exitButton) {
            exitApplication();
            return;
        }

    try { 
        double amount = Double.parseDouble(
            amountField.getText());

            if (amount <= 0 || !Double.isFinite(amount)) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a value greater than zero.");
                return;
            }

            if (e.getSource() == setBalanceButton) {
                account.deposit(amount);
                balanceInitialized = true;
                setBalanceButton.setEnabled(false);

            } else if (!balanceInitialized) {
                JOptionPane.showMessageDialog(this,
                    "Please set the starting balance first.");
                return;
            } else if (e.getSource() == depositButton) {
                account.deposit(amount);
            } else if (e.getSource() == withdrawButton) {
                boolean overdraft = amount > account.getBalance();
                account.processWithdrawal(amount);

                if (overdraft) {
                    JOptionPane.showMessageDialog(this,
                        "Overdraft fee of $30.00 assessed.\n"
                        + "Remaining Balance: "
                        + account.getFormattedBalance());
                }
            }
            
            updateBalanceLabel();
            amountField.setText("");

    
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid dollar amount.");
            
        }
    }

    private void updateBalanceLabel() {
        balanceLabel.setText("Balance: " + account.getFormattedBalance());
    }

    private void exitApplication() {

        JOptionPane.showMessageDialog(this,
            "Final Balance: " + account.getFormattedBalance());

        System.exit(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankAccountGUI());
    }
}