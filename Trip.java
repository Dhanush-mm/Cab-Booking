import java.util.*;

class Trip {
    String tripId;
    int customerId;
    int driverId;
    char pickup;
    char drop;
    String status;
    int fare;
    int startTime;
    int endTime;
    public List<Trip> trip=new ArrayList<>();
    public Trip(String tripId,int customerId,int driverId,char pickup,char drop,String status,int fare,int startTime,int endTime)
    {
        this.tripId=tripId;
        this.customerId=customerId;
        this.driverId=driverId;
        this.pickup=pickup;
        this.drop=drop;
        this.status=status;
        this.fare=fare;
        this.startTime=startTime;
        this.endTime=endTime;
    }

    @Override
    public String toString()
    {
        return "TripId: "+tripId+", CustomerId: "+customerId+", driverId: "+driverId+", pickup: "+pickup+", drop: "+drop+", status: "+status+", fare: "+fare+", startTime: "+startTime+", endTime: "+endTime;
    }
}
