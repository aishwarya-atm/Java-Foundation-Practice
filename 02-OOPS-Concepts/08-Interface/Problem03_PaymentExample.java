interface Payment{
    void pay();
}

class UPI implements Payment{
    public void pay(){
        System.out.println("Payment is done through UPI");
    }
}
class CreditCard implements Payment{
    public void pay(){
        System.out.println("Payment is donw through credit card");
    } 
}
public class Problem03_PaymentExample {
    public static void main(String[] args){
        UPI u = new UPI();
        u.pay();
        CreditCard  c = new CreditCard();
        c.pay();
    }
}
