import java.util.ArrayList;
import java.util.Scanner;

public class CabBookingSystem {
    private final ArrayList<Driver> drivers;
    private final ArrayList<Booking> bookings;
    private int nextBookingId;
    private final Scanner scanner;

    public CabBookingSystem() {
        drivers = new ArrayList<>();
        bookings = new ArrayList<>();
        nextBookingId = 1001;
        scanner = new Scanner(System.in);
        loadSampleDrivers();
    }

    public static void main(String[] args) {
        new CabBookingSystem().start();
    }

    public void start() {
        runRequiredExamples();
        runMenu();
    }

    private void loadSampleDrivers() {
        drivers.add(new Driver(101, "Arun", "Bike"));
        drivers.add(new Driver(102, "Kumar", "Bike"));
        drivers.add(new Driver(103, "Ravi", "Auto"));
        drivers.add(new Driver(104, "Suresh", "Auto"));
        drivers.add(new Driver(105, "Bala", "Sedan"));
        drivers.add(new Driver(106, "Ajith", "Sedan"));
    }

    private void runMenu() {
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = readInteger("Enter your choice: ");
            switch (choice) {
                case 1:
                    handleNewBooking();
                    break;
                case 2:
                    displayAllBookings();
                    break;
                case 3:
                    displayDrivers();
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using Cab Booking System.");
                    break;
                default:
                    System.out.println("Invalid menu choice. Please select 1 to 4.");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n========== CAB BOOKING SYSTEM ==========");
        System.out.println("1. Book a cab");
        System.out.println("2. View all bookings");
        System.out.println("3. View driver details");
        System.out.println("4. Exit");
    }

    private void handleNewBooking() {
        String riderName = readNonEmptyText("Enter rider name: ");
        Vehicle vehicle = chooseVehicle();
        double distance = readPositiveDistance();
        try {
            Booking booking = bookCab(riderName, vehicle, distance);
            booking.displayBookingDetails();
        } catch (NoDriverAvailableException | IllegalArgumentException exception) {
            System.out.println("Booking failed: " + exception.getMessage());
        }
    }

    private Vehicle chooseVehicle() {
        System.out.println("\nChoose vehicle: 1. Bike  2. Auto  3. Sedan");
        int choice = readInteger("Enter vehicle choice: ");
        switch (choice) {
            case 1:
                return new Bike();
            case 2:
                return new Auto();
            case 3:
                return new Sedan();
            default:
                throw new IllegalArgumentException("Invalid vehicle choice. Select 1, 2 or 3.");
        }
    }

    public Booking bookCab(String riderName, Vehicle vehicle, double distance)
            throws NoDriverAvailableException {
        validateBookingDetails(riderName, vehicle, distance);
        Driver assignedDriver = findAvailableDriver(vehicle.getVehicleType());
        Booking booking = new Booking(nextBookingId, riderName, vehicle, assignedDriver, distance);
        booking.calculateFare();
        bookings.add(booking);
        assignedDriver.setAvailable(false);
        nextBookingId++;
        return booking;
    }

    private void validateBookingDetails(String riderName, Vehicle vehicle, double distance) {
        if (riderName == null || riderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Rider name cannot be empty.");
        }
        if (vehicle == null) {
            throw new IllegalArgumentException("Please select a valid vehicle.");
        }
        if (!Double.isFinite(distance) || distance <= 0) {
            throw new IllegalArgumentException("Distance must be greater than zero.");
        }
    }

    public Driver findAvailableDriver(String vehicleType) throws NoDriverAvailableException {
        for (Driver driver : drivers) {
            boolean matchingType = driver.getVehicleType().equalsIgnoreCase(vehicleType);
            if (matchingType && driver.isAvailable()) {
                return driver;
            }
        }
        throw new NoDriverAvailableException("No free " + vehicleType + " driver is available.");
    }

    private void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings have been made yet.");
            return;
        }
        for (Booking booking : bookings) {
            System.out.printf("Booking %d | %s | %s | %.2f km | Rs. %.2f%n",
                    booking.getBookingId(), booking.getRiderName(),
                    booking.getVehicle().getVehicleType(), booking.getDistance(),
                    booking.getTotalFare());
        }
    }

    private void displayDrivers() {
        System.out.println("\n------------- DRIVER LIST --------------");
        for (Driver driver : drivers) {
            String status = driver.isAvailable() ? "Available" : "Assigned";
            System.out.printf("%d | %-10s | %-5s | %s%n",
                    driver.getDriverId(), driver.getDriverName(),
                    driver.getVehicleType(), status);
        }
    }

    private String readNonEmptyText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Please enter a name.");
        }
    }

    private int readInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private double readPositiveDistance() {
        while (true) {
            System.out.print("Enter distance in km: ");
            try {
                double distance = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(distance) && distance > 0) {
                    return distance;
                }
                System.out.println("Distance must be greater than zero.");
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid distance.");
            }
        }
    }

    private void runRequiredExamples() {
        System.out.println("\n========== PROJECT TEST EXAMPLES ==========");
        runNormalExample("Normal case 1", "Vibul", new Bike(), 10);
        runNormalExample("Normal case 2", "Kavin", new Auto(), 5);
        runNormalExample("Normal case 3", "Raja", new Sedan(), 8);
        runInvalidDistanceExample();
        runNoDriverExample();
        System.out.println("========== END OF TEST EXAMPLES ==========\n");
    }

    private void runNormalExample(String label, String rider, Vehicle vehicle, double distance) {
        try {
            Booking booking = bookCab(rider, vehicle, distance);
            System.out.printf("%s: PASS - %s, %.1f km, fare Rs. %.2f%n",
                    label, vehicle.getVehicleType(), distance, booking.getTotalFare());
        } catch (Exception exception) {
            System.out.println(label + ": FAIL - " + exception.getMessage());
        }
    }

    private void runInvalidDistanceExample() {
        try {
            bookCab("Test Rider", new Bike(), -5);
            System.out.println("Wrong-input case 1: FAIL - invalid distance was accepted.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Wrong-input case 1: PASS - " + exception.getMessage());
        } catch (NoDriverAvailableException exception) {
            System.out.println("Wrong-input case 1: FAIL - " + exception.getMessage());
        }
    }

    private void runNoDriverExample() {
        try {
            for (Driver driver : drivers) {
                if (driver.getVehicleType().equalsIgnoreCase("Bike")) {
                    driver.setAvailable(false);
                }
            }
            bookCab("Test Rider", new Bike(), 4);
            System.out.println("Wrong-input case 2: FAIL - booking should not be possible.");
        } catch (NoDriverAvailableException exception) {
            System.out.println("Wrong-input case 2: PASS - " + exception.getMessage());
        }
    }
}
