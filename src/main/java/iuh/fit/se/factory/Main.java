package iuh.fit.se.factory;

public class Main {
    public static void main(String[] args) {

        TransportFactory factory = new TransportFactory();

        Transport transport1 = factory.createTransport("truck");
        transport1.deliver();

        Transport transport2 = factory.createTransport("ship");
        transport2.deliver();

        Transport transport3 = factory.createTransport("airplane");
        transport3.deliver();

    }
}
