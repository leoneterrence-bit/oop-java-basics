package banking;

public class BankAccount {

        private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

       public BankAccount() {
        this("TEMP001", "Not Assigned", "Savings", 0.0);
    }

        public BankAccount(String accountNumber,
                       String accountHolder,
                       String accountType,
                       double balance) {

        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber;
        } else {
            this.accountNumber = "TEMP001";
            System.out.println("Invalid account number!");
        }

        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Invalid account holder name!");
        }

        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings") ||
             accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        } else {
            System.out.println("Invalid account type!");
        }

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
            System.out.println("Invalid initial balance!");
        }
    }

        public String getAccountNumber() {
        return accountNumber;
    }

        public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber;
        } else {
            this.accountNumber = "TEMP001";
            System.out.println("Invalid account number!");
        }
    }

        public String getAccountHolder() {
        return accountHolder;
    }

        public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Invalid account holder name!");
        }
    }

       public String getAccountType() {
        return accountType;
    }

        public void setAccountType(String accountType) {
        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings") ||
             accountType.equalsIgnoreCase("Current"))) {

            this.accountType = accountType;
        } else {
            System.out.println("Invalid account type!");
        }
    }

        public double getBalance() {
        return balance;
    }

        public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;

            System.out.println("Deposit successful!");
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

       public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal must be positive!");
        }

        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        }

        else {
            balance -= amount;

            System.out.println("Withdrawal successful!");
        }
    }

        public void displayAccountDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Account Balance: Ksh " + balance);

        System.out.println("-------------------------");
    }
}
