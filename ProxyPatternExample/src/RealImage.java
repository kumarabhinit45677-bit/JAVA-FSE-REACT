public class RealImage implements Image {
    private final String imageUrl;

    public RealImage(String imageUrl) {
        this.imageUrl = imageUrl;
        loadFromRemoteServer();
    }

    private void loadFromRemoteServer() {
        System.out.println("Loading image from remote server: " + imageUrl);
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + imageUrl);
    }
}
