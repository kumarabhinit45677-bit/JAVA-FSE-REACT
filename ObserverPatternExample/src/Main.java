public class Main {
    public static void main(String[] args) {
        StockMarket stockMarket = new StockMarket();
        Observer mobileApp = new MobileApp();
        Observer webApp = new WebApp();

        stockMarket.registerObserver(mobileApp);
        stockMarket.registerObserver(webApp);

        stockMarket.setStockPrice("ABC", 145.75);
        stockMarket.deregisterObserver(webApp);
        stockMarket.setStockPrice("ABC", 148.20);
    }
}
