public class Main {
    public static void main(String[] args) {
        PaymentProcessor stripeProcessor = new StripePaymentAdapter(new StripeGateway());
        PaymentProcessor payPalProcessor = new PayPalPaymentAdapter(new PayPalGateway());

        stripeProcessor.processPayment(120.50);
        payPalProcessor.processPayment(89.99);
    }
}
