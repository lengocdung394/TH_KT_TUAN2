package iuh.fit.se.singleton;

public class Logger {
    // instance duy nhất
    private static Logger instance;

    // constructor private
    private Logger() {
        System.out.println("Logger created!");
    }

    // lấy instance
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    // hàm log
    public void log(String message) {
        System.out.println("LOG: " + message);
    }
}
