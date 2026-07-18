import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot allocatedSpot;
    private final ParkingFloor floor;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;
    private PaymentStatus status;

    public ParkingTicket(Vehicle vehicle, ParkingSpot spot, ParkingFloor floor) {
        this.ticketId = "TCK-" + UUID.randomUUID().toString().substring(0, 8);
        this.vehicle = vehicle;
        this.allocatedSpot = spot;
        this.floor = floor;
        this.entryTime = LocalDateTime.now();
        this.status = PaymentStatus.PENDING;
    }

    public void completePayment(double fee) {
        this.exitTime = LocalDateTime.now();
        this.fee = fee;
        this.status = PaymentStatus.COMPLETED;
    }

    // Getters
    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getAllocatedSpot() { return allocatedSpot; }
    public ParkingFloor getFloor() { return floor; }
    public LocalDateTime getEntryTime() { return entryTime; }
}