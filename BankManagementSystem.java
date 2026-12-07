public class BankManagementSystem {

    public static void main(String[] args) {

        // Create BankAccount object
        BankAccount account1 =
                new BankAccount(1001, "Nethmi", 50000);

        // Display account details
        account1.displayAccount();

        // Deposit money
        account1.deposit(10000);

        // Display updated balance
        account1.displayAccount();

        // Withdraw money
        account1.withdraw(5000);

        // Display updated balance
        account1.displayAccount();
    }
}