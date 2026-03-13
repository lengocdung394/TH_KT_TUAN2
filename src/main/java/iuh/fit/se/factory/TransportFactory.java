package iuh.fit.se.factory;

public class TransportFactory {
    public Transport createTransport(String type) {

        if (type.equalsIgnoreCase("truck")) {
            return new Truck();
        }

        if (type.equalsIgnoreCase("ship")) {
            return new Ship();
        }

        if (type.equalsIgnoreCase("airplane")) {
            return new Airplane();
        }

        return null;
    }
}
