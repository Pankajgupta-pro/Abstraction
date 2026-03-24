abstract class Payment{
    abstract void pay(double amount);
    void recipt(){
        System.out.println("payment recipt");

    }
}

class UsingCard extends Payment{
    void pay(double amount){
        System.out.println("Amount is:" + amount);
    }
    
}
class UsingUPI extends Payment{
    void pay(double amount){
        System.out.println("Amount is:" + amount);
    }
}
class Abstraction_Using_Class{
    public static void main(String[]args){
        Payment c = new UsingCard();
        c.pay(2000);
        c.recipt();
        Payment u = new UsingUPI();
        u.pay(5000);
        u.recipt();

    }
}