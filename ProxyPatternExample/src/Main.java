public class Main {
    public static void main(String[] args) {
        Image image = new ProxyImage("https://example.com/product.png");

        image.display();
        image.display();
    }
}
