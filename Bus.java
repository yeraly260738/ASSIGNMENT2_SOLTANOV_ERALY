// Child class extending TransportVehicle
// Demonstrates INHERITANCE and POLYMORPHISM
public class Bus extends TransportVehicle {
    private boolean doubleDecker;

    // Constructor for a regular bus
    public Bus(String busNumber, String routeName, int capacity, double ticketPrice) {
        this(busNumber, routeName, capacity, ticketPrice, false);
    }

    // Constructor with double-decker option
    public Bus(String busNumber, String routeName, int capacity, double ticketPrice, boolean doubleDecker) {
        super(busNumber, routeName, capacity, ticketPrice);
        this.doubleDecker = doubleDecker;
    }

    public boolean isDoubleDecker() {
        return doubleDecker;
    }

    public void setDoubleDecker(boolean doubleDecker) {
        this.doubleDecker = doubleDecker;
    }

    @Override
    public String getVehicleType() {
        return doubleDecker ? "Double-Decker Bus" : "Standard Bus";
    }

    @Override
    public double calculateDailyCost() {
        // Double-decker buses use more fuel than standard buses
        return doubleDecker ? 180.0 : 120.0;
    }
}
