public class ParkingSpot implements Comparable<ParkingSpot>{
    private final SpotType type;
    private final String spotId;
    private Boolean isAvaliable = true;
    private final int spotNumber;
    private final int floorNumber;

    ParkingSpot(String spotId, SpotType type, int spotNumber, int floorNumber ){
        this.type = type;
        this.spotId = spotId;
        this.spotNumber = spotNumber;
        this.floorNumber = floorNumber;
    }


    public synchronized boolean reserve(){
        if(!isAvaliable) return false;
        this.isAvaliable = false;
        return true;
    }

    public synchronized void release(){
          isAvaliable = true;
    }

    @Override
   public int compareTo(ParkingSpot o){
        if(o.floorNumber != this.floorNumber){
            return Integer.compare(this.floorNumber, o.floorNumber);
        }
        return Integer.compare(this.spotNumber, o.spotNumber);
    }

    public String getSpotId(){return spotId; }
    public SpotType getType(){ return type; }
    public Boolean getIsAvaliable(){
        return isAvaliable;
    }

}

