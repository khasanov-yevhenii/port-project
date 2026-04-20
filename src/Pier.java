
public class Pier {
    private String name;
    private Ship ship;

    public Pier(String name) {
        this.name = name;
    }

    public boolean isFree() {
        return ship == null;
    }

    public void assignShip(Ship ship) {
        this.ship = ship;
        System.out.println(ship.getName() + " docked at " + name);
    }

    public void releaseShip() {
        System.out.println(ship.getName() + " left " + name);
        ship = null;
    }

    public Ship getShip() {
        return ship;
    }
}
