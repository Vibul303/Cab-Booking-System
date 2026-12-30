public class Bike implements Vehicle {
    private final double ratePerKm;

    public Bike() {
        this.ratePerKm = 10.0;
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }

    @Override
    public double getRatePerKm() {
        return ratePerKm;
    }
}
