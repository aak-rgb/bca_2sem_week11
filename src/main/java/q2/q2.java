package q2;

interface Account{
    void deposit();
    void withdraw();
    static void aboutBank(){
        System.out.println("This bank is reserve bank of india.");
    }
    default void takeLoan(){
        System.out.println("Loans are available for taken.");
    }
}
class Saving implements Account{
    public void deposit(){
        System.out.println("The amount is deposited in your saving account");
    }
    public void withdraw(){
        System.out.println("The amount is withdrawn from your saving account");
    }
    public void takeLoan(){
        Account.super.takeLoan();
        System.out.println("Loan is taken");
    }
}

class Current implements Account{
    public void deposit(){
        System.out.println("The amount is deposited in current account");
    }
    public void withdraw(){
        System.out.println("The amount is withdrawn from your current account");
    }
}

public class q2 {
    public static void main(String[] args) {
        Current c= new Current();
        c.deposit();
        c.withdraw();
        
        Saving s=new Saving();
        s.deposit();
        s.withdraw();
        s.takeLoan();
        
    }
}
