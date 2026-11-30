import java.text.NumberFormat;
import java.util.Locale;

public class BankAccount {

    // Fields
    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    // Constructor
    public BankAccount() {
        balance = 0.0;
    }

    // Deposit money
    public void deposit(double amount) {
       if(amount<=0 || !Double.isFinite(amount)) {
            System.out.println("Invalid deposit amount.");
        } else {
            balance += amount;
        }
        System.out.println("Remaining Balance: " + getFormattedBalance());
    
    }
    // Withdraw money
    public void withdrawal(double amount) {
        if(amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        balance -= amount;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAccountID() {
        return accountID;
    }

    public double getBalance() {
        return balance;
    }
    public String getFormattedBalance() {
        NumberFormat currency = 
            NumberFormat.getCurrencyInstance(Locale.US);
        return currency.format(balance);
    }
    // Display account information
    public void accountSummary() {
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.println("Balance:" + getFormattedBalance());
    }
}