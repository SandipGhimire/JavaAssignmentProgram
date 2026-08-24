class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class Account {
    private final String accountNumber;
    private double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero. Given: " + amount);
        }
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero. Given: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Account " + accountNumber + " has insufficient balance. Available: "
                            + balance + ", Requested: " + amount);
        }
        balance -= amount;
    }

    public void transferTo(Account target, double amount) throws InsufficientBalanceException {
        this.withdraw(amount);   // may throw InsufficientBalanceException / InvalidAmountException
        target.deposit(amount);
    }
}

public class BankingApp {
    public static void main(String[] args) {
        Account accA = new Account("ACC-001", 10000.0);
        Account accB = new Account("ACC-002", 2000.0);

        System.out.println("===== Test 1: Successful Deposit =====");
        try {
            accA.deposit(500);
            System.out.println("Deposit successful. ACC-001 balance: " + accA.getBalance());
        } catch (InvalidAmountException e) {
            System.out.println("Invalid amount: " + e.getMessage());
        } finally {
            System.out.println("Finally: Deposit attempt finished.\n");
        }

        System.out.println("===== Test 2: Invalid Deposit Amount (Unchecked) =====");
        try {
            accA.deposit(-100);
        } catch (InvalidAmountException e) {
            System.out.println("Invalid amount: " + e.getMessage());
        } finally {
            System.out.println("Finally: Deposit attempt finished.\n");
        }

        System.out.println("===== Test 3: Successful Withdrawal =====");
        try {
            accA.withdraw(1000);
            System.out.println("Withdrawal successful. ACC-001 balance: " + accA.getBalance());
        } catch (InsufficientBalanceException e) {
            System.out.println("Insufficient balance: " + e.getMessage());
        } catch (InvalidAmountException e) {
            System.out.println("Invalid amount: " + e.getMessage());
        } finally {
            System.out.println("Finally: Withdrawal attempt finished.\n");
        }

        System.out.println("===== Test 4: Withdrawal With Insufficient Balance (Checked) =====");
        try {
            accB.withdraw(5000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Insufficient balance: " + e.getMessage());
        } catch (InvalidAmountException e) {
            System.out.println("Invalid amount: " + e.getMessage());
        } finally {
            System.out.println("Finally: Withdrawal attempt finished.\n");
        }

        System.out.println("===== Test 5: Fund Transfer (ACC-001 -> ACC-002) =====");
        try {
            accA.transferTo(accB, 3000);
            System.out.println("Transfer successful.");
            System.out.println("ACC-001 balance: " + accA.getBalance());
            System.out.println("ACC-002 balance: " + accB.getBalance());
        } catch (InsufficientBalanceException e) {
            System.out.println("Transfer failed - insufficient balance: " + e.getMessage());
        } catch (InvalidAmountException e) {
            System.out.println("Transfer failed - invalid amount: " + e.getMessage());
        } finally {
            System.out.println("Finally: Transfer attempt finished.\n");
        }

        System.out.println("===== Test 6: Failed Fund Transfer (Insufficient Balance) =====");
        try {
            accB.transferTo(accA, 100000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Transfer failed - insufficient balance: " + e.getMessage());
        } catch (InvalidAmountException e) {
            System.out.println("Transfer failed - invalid amount: " + e.getMessage());
        } finally {
            System.out.println("Finally: Transfer attempt finished.\n");
        }

        System.out.println("===== Final Balances =====");
        System.out.println("ACC-001: " + accA.getBalance());
        System.out.println("ACC-002: " + accB.getBalance());
    }
}
