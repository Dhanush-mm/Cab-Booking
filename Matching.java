import static java.sql.DriverManager.drivers;
import java.util.*;
class Matching {
    int searchRadiusKm;
    int maxWaitSeconds;
    public Matching(int searchRadiusKm,int maxWaitSeconds)
    {
        this.searchRadiusKm=searchRadiusKm;
        this.maxWaitSeconds=maxWaitSeconds;
    }
    public static Driver findNearestDriver(char location,String rideType,List<Driver> drivers)
    {
        Driver selectedDriver=null;
        int mindistance=Integer.MAX_VALUE;
        for(Driver driver:drivers)
        {
            char driverlocation=driver.location;
            int distance=Math.abs(driverlocation-location);
            if(driver.isOnline && driver.vehicleDetails.equals(rideType))
            {
                if(selectedDriver==null || distance<mindistance || (distance==mindistance && driver.earningsToday<selectedDriver.earningsToday))
                {
                    selectedDriver=driver;
                    mindistance=distance;
                }
            }
        }
        return selectedDriver;
    }
}
