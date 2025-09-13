import java.lang.String;
import java.util.Scanner;
class Account{
     String accountHolder;
     double balance;
     Account(String accountHolder,double balance){
          this.accountHolder=accountHolder;
          this.balance=balance;
     }
     void deposit(double amount){
         balance+=amount;
         System.out.println(amount+"deposied,new balance:"+balance);
     }
     void displayBalance(){
        System.out.println("Balance:"+balance);
     }
}
class SavingAccount extends Account{
     private double intrestRate;
     public SavingAccount(String accountHolder,double initialBalance,double intrestRate){
             super(accountHolder,initialBalance);
             this.intrestRate=intrestRate;
     }
     void addIntrest(){
         double intrest=balance+intrestRate/100;
         balance+=intrest;
         System.out.println("New balance:"+balance);
     }
}
class CurrentAccount extends Account{
     double overdraftlimit;
     CurrentAccount(String accountHolder,double initialBalance,double overdraftlimit){
              super(accountHolder,initialBalance);
              this.overdraftlimit=overdraftlimit;
    }
    void withdraw(double amount){
        if(balance-amount<-overdraftlimit){
            System.out.println("Overdraft exeeded");
        }else{
           balance-=amount;
           System.out.println(amount+"withdraw,New balance:"+balance);
        }
   }
}
public class HierarchicalInheritance{
      public static void main(String[] args){
         SavingAccount s=new SavingAccount("Thanishka",5000,5);
         s.deposit(1000);
         s.addIntrest();
         s.displayBalance();
      }
}
