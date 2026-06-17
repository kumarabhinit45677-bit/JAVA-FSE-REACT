public class WebApp implements Observer {
    @Override
    public void update(String stockSymbol, double price) {
        System.out.println("Web app received update: " + stockSymbol + " is now $" + price);
    }
}
