public class Sedan implements Vehicle {
    private final double ratePerKm;

    public Sedan() {
        this.ratePerKm = 20.0;
    }

    @Override
    public String getVehicleType() {
        return "Sedan";
    }

    @Override
    public double getRatePerKm() {
        return ratePerKm;
    }
}
