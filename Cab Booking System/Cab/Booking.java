public class Booking {
    private final int bookingId;
    private final String riderName;
    private final Vehicle vehicle;
    private final Driver driver;
    private final double distance;
    private double totalFare;

    public Booking(int bookingId, String riderName, Vehicle vehicle,
                   Driver driver, double distance) {
        this.bookingId = bookingId;
        this.riderName = riderName;
        this.vehicle = vehicle;
        this.driver = driver;
        this.distance = distance;
    }

    public double calculateFare() {
        totalFare = distance * vehicle.getRatePerKm();
        return totalFare;
    }

    public void displayBookingDetails() {
        System.out.println("\n========== BOOKING CONFIRMED ==========");
        System.out.println("Booking ID : " + bookingId);
        System.out.println("Rider      : " + riderName);
        System.out.println("Vehicle    : " + vehicle.getVehicleType());
        System.out.println("Driver     : " + driver.getDriverName());
        System.out.println("Distance   : " + distance + " km");
        System.out.printf("Rate       : Rs. %.2f per km%n", vehicle.getRatePerKm());
        System.out.printf("Total fare : Rs. %.2f%n", totalFare);
        System.out.println("=======================================\n");
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getRiderName() {
        return riderName;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Driver getDriver() {
        return driver;
    }

    public double getDistance() {
        return distance;
    }

    public double getTotalFare() {
        return totalFare;
    }
}
