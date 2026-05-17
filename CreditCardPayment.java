package baikha2;

public class CreditCardPayment extends Payment implements Refundable{
    public CreditCardPayment(double amount){
        super(amount);
    }
    @Override
    public void pay(){
        System.out.println("Thanh toán qua thẻ tín dụng");
    }

    @Override
    public void refund(){
        System.out.println("Hoàn tiền qua thẻ tín dụng");
    }
}
