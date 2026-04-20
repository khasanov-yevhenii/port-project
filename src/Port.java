
import java.util.*;

public class Port {
    private List<Pier> piers;
    private int capacity;
    private int containers;

    public Port(int pierCount, int capacity) {
        this.capacity = capacity;
        this.containers = 0;
        this.piers = new ArrayList<>();
        for (int i = 0; i < pierCount; i++) {
            piers.add(new Pier("Pier-" + (i+1)));
        }
    }

    public void addShip(Ship ship) {
        for (Pier pier : piers) {
            if (pier.isFree()) {
                pier.assignShip(ship);
                return;
            }
        }
        System.out.println("No free piers for " + ship.getName());
    }

    public void process() {
        for (Pier pier : piers) {
            if (!pier.isFree()) {
                Ship ship = pier.getShip();
                int load = ship.getLoad();
                if (containers + load <= capacity) {
                    containers += load;
                    System.out.println(ship.getName() + " loaded " + load);
                } else {
                    System.out.println("Port capacity exceeded!");
                }
                pier.releaseShip();
            }
        }
        System.out.println("Total containers in port: " + containers);
    }
}
