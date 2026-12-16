// Part 2, Task 2: Bank Account
// Encapsulation and early return.

class BankAccount {
    private double balance;
    private final String accountNumber;

    BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance >= 0 ? initialBalance : 0;
    }

    void deposit(double amount) {
        if (amount < 0) {
            return;
        }
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds");
            return;
        }
        if (amount < 0) {
            return;
        }
        balance -= amount;
    }

    double getBalance() {
        return balance;
    }

    String getAccountNumber() {
        return accountNumber;
    }
}
