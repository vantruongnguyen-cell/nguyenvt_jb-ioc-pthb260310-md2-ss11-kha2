package baikha2;

public abstract class Payment {
    private  double amount;
    public  Payment(double amount){
        this.amount = amount;
    }
    public abstract void pay();
    public void printAmount(){
        System.out.println("Tổng thanh toán: " + amount);
    }

}
