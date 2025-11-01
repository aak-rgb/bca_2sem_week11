package q1;

interface Account{
    void deposit();
    void withdraw();
    static void aboutBank(){
        
    }
}
class Saving implements Account{
    public void deposit(){
        System.out.println("The amount is deposited in your saving account");
    }
    public void withdraw(){
        System.out.println("The amount is withdrawn from your saving account");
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

public class q1 {
    public static void main(String[] args) {
        Current c= new Current();
        c.deposit();
        c.withdraw();
        
        Saving s=new Saving();
        s.deposit();
        s.withdraw();
        
    }
}
