
package q5;
interface Device{
    void powerOn();
}
interface SmartDevice extends Device{
    void connectWiFi();
}
class SmartPhone implements SmartDevice{
    public void powerOn(){
        System.out.println("Turned on");
    }
    public void connectWiFi(){
        System.out.println("Wifi is connected");
    }
}
public class q5 {
    public static void main(String[] args) {
        SmartPhone s= new SmartPhone();
        s.connectWiFi();
        s.powerOn();
    }
    
}
