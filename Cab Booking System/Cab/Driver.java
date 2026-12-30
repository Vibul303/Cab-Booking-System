public class Driver {
    private final int driverId;
    private final String driverName;
    private final String vehicleType;
    private boolean available;

    public Driver(int driverId, String driverName, String vehicleType) {
        this.driverId = driverId;
        this.driverName = driverName;
        this.vehicleType = vehicleType;
        this.available = true;
    }

    public int getDriverId() {
        return driverId;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
