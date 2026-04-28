class Driver{
    int driverId;
    String name;
    String phone;
    String vehicleDetails;
    int rating;
    char location='A';
    boolean isOnline=true;
    int earningsToday;

    public Driver(int driverId,String name,String phone,String vehicleDetails, int rating,char location, boolean isOnline,int earningsToday)
    {
        this.driverId=driverId;
        this.name=name;
        this.phone=phone;
        this.vehicleDetails=vehicleDetails;
        this.rating=rating;
        this.location=location;
        this.isOnline=isOnline;
        this.earningsToday=earningsToday;
    }
    public boolean isAvailable(int requestTime)
    {
        if(Main.trips.isEmpty()) return true;
        Trip trip= Main.trips.get(Main.trips.size()-1);
        return trip.endTime>=requestTime;
    }
}