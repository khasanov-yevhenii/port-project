
public class Main {
    public static void main(String[] args) {
        Port port = new Port(3, 1000);
        port.addShip(new Ship("Ship-1", 200));
        port.addShip(new Ship("Ship-2", 150));
        port.process();
    }
}
