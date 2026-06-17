public class Main {
    public static void main(String[] args) {
        PaymentContext paymentContext = new PaymentContext();

        paymentContext.setPaymentStrategy(new CreditCardPayment("4111111111111111"));
        paymentContext.executePayment(250.00);

        paymentContext.setPaymentStrategy(new PayPalPayment("customer@example.com"));
        paymentContext.executePayment(75.50);
    }
}
