public class SingletonTest {
    public static void main(String[] args) {
        Logger firstLogger = Logger.getInstance();
        Logger secondLogger = Logger.getInstance();

        firstLogger.log("Application started");
        secondLogger.log("Processing request");

        if (firstLogger == secondLogger) {
            System.out.println("Only one Logger instance is used.");
        } else {
            System.out.println("Different Logger instances were created.");
        }
    }
}
