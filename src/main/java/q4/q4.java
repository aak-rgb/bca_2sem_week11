
package q4;

interface Printer{
    void connect();
    default void details(){
        System.out.println("This is a printer");
    }
}
interface Scanner{
    void connect();
    default void details(){
        System.out.println("This is a Scanner");
    }
}
class MultiFunctionMachine implements Printer, Scanner{
    public void connect(){
        System.out.println("CONNECTED!");
    }
    public void details(){
        Printer.super.details();
        Scanner.super.details();
    }
}
public class q4 {
    public static void main(String[] args) {
        MultiFunctionMachine m= new MultiFunctionMachine();
        m.connect();
        m.details();
    }
    
}
