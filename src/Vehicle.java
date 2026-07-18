public abstract class Vehicle {

    private final String vehiclePlate;
    private final VehicleType type;

    public Vehicle(String vehiclePlate, VehicleType type) {
        this.vehiclePlate = vehiclePlate;
        this.type = type;
    }

    public VehicleType getType(){
        return type;
    }

    public String getVehiclePlate(){
        return vehiclePlate;
    }

}
