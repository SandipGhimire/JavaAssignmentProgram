class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive. Given: " + amount);
        }
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive. Given: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient balance. Available: " + balance + ", Requested: " + amount);
        }
        balance -= amount;
        System.out.println("Withdrew: " + amount + " | New Balance: " + balance);
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Sandip Ghimire", 5000.0);

        System.out.println("===== Test 1: Valid Deposit =====");
        try {
            account.deposit(1500);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally: Deposit operation attempted.\n");
        }

        System.out.println("===== Test 2: Invalid Deposit (Negative Amount) =====");
        try {
            account.deposit(-200);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally: Deposit operation attempted.\n");
        }

        System.out.println("===== Test 3: Valid Withdrawal =====");
        try {
            account.withdraw(1000);
        } catch (IllegalArgumentException | InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally: Withdrawal operation attempted.\n");
        }

        System.out.println("===== Test 4: Withdrawal With Insufficient Balance =====");
        try {
            account.withdraw(50000);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally: Withdrawal operation attempted.\n");
        }

        System.out.println("===== Test 5: Invalid Withdrawal (Negative Amount) =====");
        try {
            account.withdraw(-100);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally: Withdrawal operation attempted.\n");
        }

        System.out.println("===== Final Balance: " + account.getBalance() + " =====");
    }
}
