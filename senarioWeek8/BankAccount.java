package senarioWeek8;
import java.util.Scanner;


/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    int accNumber;
    String accName;
    double balance;
    
    public BankAccount(int accNumber, String accName, int balance){
        this.accNumber=accNumber;
        this.accName=accName;
        this.balance=balance;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
  
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient amount.");
        }
    }
    
    public void displayBalance() {
        System.out.println("~~~~~ Account Details ~~~~~");
        System.out.println("Account Number: " + accNumber);
        System.out.println("Holder Name: " + accName);
        System.out.println("Current Balance: " + balance);
        System.out.println();
    }
}
