package HCL;


import HCL.BankAccount;
import HCL.Banking;
import HCL.Customer;

interface Banking {
    void deposit(double amount);
    void withdraw(double amount) throws Exception;
}

interface Customer {
    void showDetails();
}

public class BankAccount implements Banking, Customer {

    int accNo = 101;
    String name = "Manshi";
    double balance = 5000;

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient Balance");
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    public void showDetails() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();

        try {
            b.showDetails();
            b.deposit(2000);
            b.withdraw(9000); // exception
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
