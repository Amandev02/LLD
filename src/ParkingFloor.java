import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class ParkingFloor {
    private final int floorId;
    private final Map<SpotType, PriorityQueue<ParkingSpot>> freeSpots;

    public ParkingFloor(int floorId){
        this.floorId = floorId;
        this.freeSpots = new HashMap<>();
        for(SpotType type : SpotType.values()){
            freeSpots.put(type , new PriorityQueue<>());
        }
    }

    public void addParkingSpot(ParkingSpot spot){
        freeSpots.get(spot.getType()).add(spot);
    }

    public ParkingSpot getNearestSpotStrategy(SpotType type){
        PriorityQueue<ParkingSpot> pq = freeSpots.get(type);
        synchronized (pq) {
            while (!pq.isEmpty()) {
                ParkingSpot spot = pq.peek();
                if (spot.getIsAvaliable() && spot.reserve()) {
                    return pq.poll();
                } else pq.poll();
            }
        }
        return null;
    }

    public void returnSpot(ParkingSpot spot){
        PriorityQueue<ParkingSpot> pq = freeSpots.get(spot.getType());
        synchronized (pq){
            pq.add(spot);
            spot.release();
        }
    }



}
