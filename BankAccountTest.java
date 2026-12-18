public class BankAccountTest {

    public static void main(String[] args) {

        // Create a checking account
        CheckingAccount account = new CheckingAccount();

        // Set account information
        account.setFirstName("John");
        account.setLastName("Doe");
        account.setAccountID(12345);
        account.setInterestRate(2.5);

        System.out.println("\nTest 1: First Deposit");
        account.deposit(200);
        account.displayAccount();
       
        System.out.println("\nTest 2: Normal Withdrawal");
        account.processWithdrawal(50);
        
        System.out.println("\nTest 3: Exact Balance");
        account.processWithdrawal(150);

        System.out.println("\nTest 4: First Overdraft");
        account.processWithdrawal(100);

        System.out.println("\nTest 5: Second Overdraft");
        account.processWithdrawal(50);

        System.out.println("\nTest 6: Invalid Withdrawal");
        account.processWithdrawal(-20);

        System.out.println("\nTest 7: Zero Withdrawal");
        account.processWithdrawal(0);

        System.out.println("\nTest 8: Second Deposit");
        account.deposit(100);

        System.out.println("\nTest 9: Third Deposit and Double Withdrawal");
        account.deposit(500);
        account.processWithdrawal(200);
        account.processWithdrawal(0);

        System.out.println("\nTest 10: Zero Deposit");
        account.deposit(0);

        System.out.println("\nTest 11: Negative Deposit");
        account.deposit(-100);

        System.out.println("\nAccount Summary");
        account.displayAccount();
    }
}    
      