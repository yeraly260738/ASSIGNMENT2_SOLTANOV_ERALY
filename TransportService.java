import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

// Manages the data pool of vehicles and commuters
// Supports searching, filtering, and sorting
public class TransportService {
    private String serviceName;
    private String city;
    private List<TransportVehicle> fleet; // Can store Bus, ElectricBus, etc.
    private List<Commuter> commuters;

    public TransportService(String serviceName, String city) {
        this.serviceName = serviceName;
        this.city = city;
        this.fleet = new ArrayList<>();
        this.commuters = new ArrayList<>();
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<TransportVehicle> getFleet() {
        return fleet;
    }

    public List<Commuter> getCommuters() {
        return commuters;
    }

    // Add without duplicates (relies on equals() and hashCode())
    public void addVehicle(TransportVehicle vehicle) {
        if (!fleet.contains(vehicle)) {
            fleet.add(vehicle);
        } else {
            System.out.println("Duplicate skipped: " + vehicle.getVehicleNumber());
        }
    }

    public void registerCommuter(Commuter commuter) {
        if (!commuters.contains(commuter)) {
            commuters.add(commuter);
        } else {
            System.out.println("Duplicate commuter skipped: ID " + commuter.getCommuterId());
        }
    }

    public int getTotalCapacity() {
        int total = 0;
        for (TransportVehicle v : fleet) {
            total += v.getCapacity();
        }
        return total;
    }

    public double getTotalDailyCost() {
        double total = 0;
        for (TransportVehicle v : fleet) {
            total += v.calculateDailyCost();
        }
        return total;
    }

    // --- SEARCHING ---
    public TransportVehicle searchVehicleByNumber(String number) {
        for (TransportVehicle v : fleet) {
            if (v.getVehicleNumber().equalsIgnoreCase(number)) {
                return v;
            }
        }
        return null;
    }

    public Commuter searchCommuterById(int id) {
        for (Commuter c : commuters) {
            if (c.getCommuterId() == id) {
                return c;
            }
        }
        return null;
    }

    // --- FILTERING ---
    public List<TransportVehicle> filterByMinCapacity(int minCapacity) {
        List<TransportVehicle> result = new ArrayList<>();
        for (TransportVehicle v : fleet) {
            if (v.getCapacity() >= minCapacity) {
                result.add(v);
            }
        }
        return result;
    }

    public List<TransportVehicle> filterByType(String typeKeyword) {
        List<TransportVehicle> result = new ArrayList<>();
        for (TransportVehicle v : fleet) {
            if (v.getVehicleType().toLowerCase().contains(typeKeyword.toLowerCase())) {
                result.add(v);
            }
        }
        return result;
    }

    public List<Commuter> filterStudentCommuters() {
        List<Commuter> result = new ArrayList<>();
        for (Commuter c : commuters) {
            if (c.isHasStudentPass()) {
                result.add(c);
            }
        }
        return result;
    }

    // --- SORTING ---
    public List<TransportVehicle> sortVehiclesByCapacityDesc() {
        List<TransportVehicle> sorted = new ArrayList<>(fleet);
        sorted.sort(Comparator.comparingInt(TransportVehicle::getCapacity).reversed());
        return sorted;
    }

    public List<TransportVehicle> sortVehiclesByDailyCostAsc() {
        List<TransportVehicle> sorted = new ArrayList<>(fleet);
        sorted.sort(Comparator.comparingDouble(TransportVehicle::calculateDailyCost));
        return sorted;
    }

    public List<Commuter> sortCommutersByBalanceDesc() {
        List<Commuter> sorted = new ArrayList<>(commuters);
        sorted.sort(Comparator.comparingDouble(Commuter::getCardBalance).reversed());
        return sorted;
    }

    @Override
    public String toString() {
        return "TransportService | " + serviceName + " (" + city + ")" +
                " | Vehicles: " + fleet.size() +
                " | Commuters: " + commuters.size() +
                " | Total Capacity: " + getTotalCapacity() +
                " | Total Daily Cost: $" + String.format("%.2f", getTotalDailyCost());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TransportService that = (TransportService) o;
        return Objects.equals(serviceName, that.serviceName) && Objects.equals(city, that.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(serviceName, city);
    }
}
