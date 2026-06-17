public class MobileApp implements Observer {
    @Override
    public void update(String stockSymbol, double price) {
        System.out.println("Mobile app received update: " + stockSymbol + " is now $" + price);
    }
}
