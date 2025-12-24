package senarioWeek8;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String [] args){
        BankAccount b1= new BankAccount(001,"Binod",1600000);
        BankAccount b2= new BankAccount(002,"Aashra",1200000);
        
        System.out.println("Initial balances:");
        b1.displayBalance();
        b2.displayBalance();

        System.out.println("\nPerforming operations:");
        b1.deposit(70000.0);
        b2.withdraw(50000.0);
        b2.deposit(60000.0);

        System.out.println("\nFinal balances:");
        b1.displayBalance();
        b2.displayBalance();
    }
}