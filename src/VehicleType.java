public enum VehicleType {
    CAR(0.4), BIKE(0.3), TRUCK(0.6);

    private final double hourlyRate;
    VehicleType(double doubleValue){
        this.hourlyRate = doubleValue;
    }

    public double getHourlyRate() { return hourlyRate; }
}
