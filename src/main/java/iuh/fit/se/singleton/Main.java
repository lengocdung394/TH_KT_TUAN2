package iuh.fit.se.singleton;

public class Main {
    public static void main(String[] args) {

        UserService userService = new UserService();
        OrderService orderService = new OrderService();

        userService.createUser();
        orderService.createOrder();
    }
}
