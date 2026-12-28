public class Main {
    public static void main(String[] args) {
        // 1. Create the main transport service (data pool)
        TransportService astanaTransit = new TransportService("City Transportation Systems", "Astana");

        // 2. Create vehicles using POLYMORPHISM (stored as TransportVehicle)
        TransportVehicle bus1 = new Bus("KZ-101", "Airport Express", 60, 2.50);
        TransportVehicle bus2 = new Bus("KZ-205", "City Center Loop", 40, 1.50);
        TransportVehicle bus3 = new Bus("KZ-300", "Tourist Line", 85, 3.00, true);
        TransportVehicle eco1 = new ElectricBus("KZ-E01", "Green Eco Route", 55, 2.00, 320);
        TransportVehicle eco2 = new ElectricBus("KZ-E02", "EXPO Express", 50, 2.00, 280);
        TransportVehicle duplicateBus = new Bus("KZ-101", "Duplicate Bus", 60, 2.50);

        astanaTransit.addVehicle(bus1);
        astanaTransit.addVehicle(bus2);
        astanaTransit.addVehicle(bus3);
        astanaTransit.addVehicle(eco1);
        astanaTransit.addVehicle(eco2);
        astanaTransit.addVehicle(duplicateBus); // Tests equals() duplicate check

        // 3. Register commuters
        Commuter c1 = new Commuter(1001, "Amina Serikova", 15.00, true);
        Commuter c2 = new Commuter(1002, "Daniyar Kassenov", 3.00, false);
        Commuter c3 = new Commuter(1003, "Yeraly Soltanov", 22.50, true);

        astanaTransit.registerCommuter(c1);
        astanaTransit.registerCommuter(c2);
        astanaTransit.registerCommuter(c3);

        // 4. Print overview and full fleet
        System.out.println("\n=== SERVICE OVERVIEW ===");
        System.out.println(astanaTransit);

        System.out.println("\n=== ALL VEHICLES (POLYMORPHISM) ===");
        for (TransportVehicle v : astanaTransit.getFleet()) {
            System.out.println(v);
        }

        // 5. Fare payment demo
        System.out.println("\n=== FARE PAYMENTS ===");
        c1.payFare(bus1.getTicketPrice()); // Student discount
        c2.payFare(bus1.getTicketPrice()); // Full fare
        c2.topUpCard(10.00);

        // 6. Searching
        System.out.println("\n=== SEARCHING ===");
        System.out.println("Search KZ-E01: " + astanaTransit.searchVehicleByNumber("KZ-E01"));
        System.out.println("Search Commuter 1003: " + astanaTransit.searchCommuterById(1003));

        // 7. Filtering
        System.out.println("\n=== FILTER: CAPACITY >= 55 ===");
        for (TransportVehicle v : astanaTransit.filterByMinCapacity(55)) {
            System.out.println(v);
        }

        System.out.println("\n=== FILTER: ELECTRIC BUSES ===");
        for (TransportVehicle v : astanaTransit.filterByType("Electric")) {
            System.out.println(v);
        }

        System.out.println("\n=== FILTER: STUDENT COMMUTERS ===");
        for (Commuter c : astanaTransit.filterStudentCommuters()) {
            System.out.println(c);
        }

        // 8. Sorting
        System.out.println("\n=== SORT: VEHICLES BY CAPACITY (HIGH TO LOW) ===");
        for (TransportVehicle v : astanaTransit.sortVehiclesByCapacityDesc()) {
            System.out.println(v);
        }

        System.out.println("\n=== SORT: VEHICLES BY DAILY COST (LOW TO HIGH) ===");
        for (TransportVehicle v : astanaTransit.sortVehiclesByDailyCostAsc()) {
            System.out.println(v);
        }

        System.out.println("\n=== SORT: COMMUTERS BY BALANCE (HIGH TO LOW) ===");
        for (Commuter c : astanaTransit.sortCommutersByBalanceDesc()) {
            System.out.println(c);
        }

        // 9. Object comparison (equals & hashCode)
        System.out.println("\n=== EQUALS & HASHCODE CHECK ===");
        System.out.println("bus1.equals(duplicateBus): " + bus1.equals(duplicateBus));
        System.out.println("Same hashCode: " + (bus1.hashCode() == duplicateBus.hashCode()));
        System.out.println("bus1.equals(eco1): " + bus1.equals(eco1));
    }
}
