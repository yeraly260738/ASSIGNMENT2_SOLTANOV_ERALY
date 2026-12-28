// Second child class extending TransportVehicle
// Demonstrates INHERITANCE and POLYMORPHISM
public class ElectricBus extends TransportVehicle {
    private int batteryRangeKm;

    public ElectricBus(String vehicleNumber, String routeName, int capacity, double ticketPrice, int batteryRangeKm) {
        super(vehicleNumber, routeName, capacity, ticketPrice);
        this.setBatteryRangeKm(batteryRangeKm);
    }

    public int getBatteryRangeKm() {
        return batteryRangeKm;
    }

    public void setBatteryRangeKm(int batteryRangeKm) {
        if (batteryRangeKm > 0) {
            this.batteryRangeKm = batteryRangeKm;
        }
    }

    @Override
    public String getVehicleType() {
        return "Electric Bus";
    }

    @Override
    public double calculateDailyCost() {
        // Electric buses are cheaper to run per day
        return 65.0;
    }

    @Override
    public String toString() {
        return super.toString() + " | Battery Range: " + batteryRangeKm + " km";
    }
}
