interface Transfer_Balance{
    void pay(double amount);
}
class Upi_Transfer implements Transfer_Balance{
    public void pay(double amount){
        System.out.println("Transfer amount is : " + amount + "Using Upi");
    }

}
 class Card_Transfer implements Transfer_Balance{
    public void pay(double amount){
        System.out.println("transfer amount is:" + amount + "Using Card");
    }
 }

class AbstractionUsing_Interface{
    public static void main(String[]args){
        Transfer_Balance u = new Upi_Transfer();
        u.pay(7000);
        Transfer_Balance c = new Card_Transfer();
        c.pay(7500);
    }
}