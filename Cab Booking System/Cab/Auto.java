public class Auto implements Vehicle {
    private final double ratePerKm;

    public Auto() {
        this.ratePerKm = 15.0;
    }

    @Override
    public String getVehicleType() {
        return "Auto";
    }

    @Override
    public double getRatePerKm() {
        return ratePerKm;
    }
}
