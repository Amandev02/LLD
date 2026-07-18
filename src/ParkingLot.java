import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private static ParkingLot instance;
    private final List<ParkingFloor> floors = new ArrayList<>();

   private ParkingLot() {
    }

    public static synchronized ParkingLot getInstance(){
           if(instance == null){
              instance = new ParkingLot();
           }
           return instance;
    }

    public void addFloors(ParkingFloor floor){
       floors.add(floor);
    }

    //Entry gate
    public ParkingTicket issueTicket(Vehicle vehicle){


    }

    //Exit gate
    void processExit(){

    }

}
