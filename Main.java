package baikha2;

public class Main {
    public static void main(String[] args) {
        Payment[] payments = {
                new CashPayment(1000000),
                new CreditCardPayment(1000000),
                new EWalletPayment(1000000)
        };
        for(Payment payment : payments){
            payment.printAmount();
            payment.pay();

            if (payment instanceof Refundable){
                ((Refundable) payment).refund();
            }

            System.out.println("-----------------");
        }

    }
}
