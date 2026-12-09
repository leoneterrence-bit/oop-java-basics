package banking;

public class Main {

    public static void main(String[] args) {

               BankAccount account1 = new BankAccount(
            "ACC001", "John Kamau", "Savings", 5000
        );

                BankAccount account2 = new BankAccount(
            "ACC002", "Mary Wanjiku", "Current", 10000
        );

                System.out.println("FIRST ACCOUNT");
        account1.displayAccountDetails();

        System.out.println("SECOND ACCOUNT");
        account2.displayAccountDetails();

                System.out.println("Account Holder: "
                + account1.getAccountHolder());

        System.out.println("Current Balance: "
                + account1.getBalance());

               account1.setAccountHolder("John Mwangi");
        account1.setAccountType("Current");

               System.out.println("\nDEPOSIT TRANSACTION");
        account1.deposit(2000);

                System.out.println("\nWITHDRAWAL TRANSACTION");
        account1.withdraw(1000);

               System.out.println("\nINVALID TRANSACTIONS");

        account1.deposit(-500);
        account1.withdraw(50000);

               System.out.println("\nUPDATED FIRST ACCOUNT");
        account1.displayAccountDetails();

                BankAccount account3 = new BankAccount();

        System.out.println("DEFAULT ACCOUNT");
        account3.displayAccountDetails();
    }
}
