public class BankAccount {

    private String owner;
    private double balance;

    public BankAccount(String owner){
        this.owner = owner;
        this.balance = 0;
    }

    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Invalid Amount");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount){
        if(balance - amount < 0){
            System.out.println("Invalid Amount");
            return;
        }
        balance -= amount;
    }

    public void printStatement(){
        System.out.println("Name: " + owner);
        System.out.println("Balance: " + balance);
    }

}
