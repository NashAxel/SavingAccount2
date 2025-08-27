public class SavingAccount {
public double balance;
public double interastRate;
public String name;
public void deposit(int x){
    balance += x;
}
public void displayCustomer(){
    System.out.println("Cutomer:" + name );
    System.out.println("Balance: " + balance);
    System.out.println("Rate: " + interastRate);
}
}

