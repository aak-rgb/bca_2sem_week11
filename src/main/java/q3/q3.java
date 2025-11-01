
package q3;
interface Bike{
    void offer();
    default void details(){
        System.out.println("Royal Enfield");
    }
}
interface Scooty{
    void offer();
    default void details(){
       System.out.println("Activa 6G");
    }
}
class BuySomething implements Bike, Scooty{
    public void offer(){
        System.out.println("50% off");
    }
    public void details(){
        Bike.super.details();
        Scooty.super.details();
    }
}
public class q3 {
    public static void main(String[] args) {
        BuySomething by= new BuySomething();
        by.details();
        by.offer();
    }
    
}
