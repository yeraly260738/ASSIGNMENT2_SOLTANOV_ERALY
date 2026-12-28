import java.util.Objects;

// Abstract class: defines common fields and rules for all transit vehicles
// Demonstrates DATA ABSTRACTION and ENCAPSULATION
public abstract class TransportVehicle {
    private String vehicleNumber;
    private String routeName;
    private int capacity;
    private double ticketPrice;

    public TransportVehicle(String vehicleNumber, String routeName, int capacity, double ticketPrice) {
        this.vehicleNumber = vehicleNumber;
        this.routeName = routeName;
        this.setCapacity(capacity);
        this.setTicketPrice(ticketPrice);
    }

    // Getters and Setters (with simple validation for encapsulation)
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice >= 0) {
            this.ticketPrice = ticketPrice;
        }
    }

    // Abstract methods: every child class must provide its own version
    public abstract String getVehicleType();
    public abstract double calculateDailyCost();

    // Common method inherited by all vehicles
    public boolean isHighCapacity() {
        return capacity >= 50;
    }

    @Override
    public String toString() {
        return getVehicleType() + " | No: " + vehicleNumber +
                " | Route: " + routeName +
                " | Capacity: " + capacity +
                " | Fare: $" + String.format("%.2f", ticketPrice) +
                " | Daily Cost: $" + String.format("%.2f", calculateDailyCost());
    }

    // Two vehicles are considered equal if they have the same vehicleNumber
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TransportVehicle)) return false;
        TransportVehicle other = (TransportVehicle) o;
        return Objects.equals(vehicleNumber, other.vehicleNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleNumber);
    }
}
