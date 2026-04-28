import java.util.*;

public class Main {
    public static List<Driver> drivers = new ArrayList<>();
    public static List<Trip> trips=new ArrayList<>();
    static int tripcounter=1;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter the no of drivers: ");
        int n = sc.nextInt();
        for (int j = 1; j <= n; j++) {
            System.out.println("Enter Driver name: ");
            String drivername = sc.next();
            sc.nextLine();
            System.out.println("Enter Driver Phoneno: ");
            String phoneno = sc.nextLine();
            System.out.println("Enter vehicle details: ");
            String vehicleDetails = sc.next();
            System.out.println("Enter Rating: ");
            int rating = sc.nextInt();
            System.out.println("Enter Driver Location: ");
            char location = sc.next().toUpperCase().charAt(0);
            System.out.println("Is Driver available: ");
            boolean isOnline = sc.nextBoolean();
            System.out.println("Driver's Today Earnings: ");
            int totalearnings = sc.nextInt();
            intialize(j, drivername, phoneno, vehicleDetails, rating, location, isOnline, totalearnings);
        }

        System.out.println("Cab Booking Application");
        while (true) {
            System.out.println("1.Book a cab");
            System.out.println(("2.Display Taxi Details"));
            System.out.println("3.Exit");
            System.out.println("Enter your choice:");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    bookCab();
                    break;
                case 2:
                    displayCabDetails();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
            }
        }


    }

    public static void intialize(int j, String drivername, String phoneno, String vehicleDetails, int rating, char location, boolean isOnline, int totalearnings) {

            drivers.add(new Driver(j, drivername, phoneno, vehicleDetails, rating, location, isOnline, totalearnings));

    }

    public static void bookCab() {
        System.out.println("Enter Customer Id: ");
        int custId=sc.nextInt();
        System.out.println("Enter pickup location: ");
        char pickup = sc.next().toUpperCase().charAt(0);
        System.out.println("Enter drop Location: ");
        char drop = sc.next().toUpperCase().charAt(0);

        System.out.println("Select Ride Type: ");
        String ridetype = sc.next();
        System.out.println("Start Time: ");
        int startTime=sc.nextInt();

        int endTime=startTime+Math.abs(pickup-drop);

        String tripid="T"+tripcounter;

        Driver selectedDriver = Matching.findNearestDriver(pickup, ridetype, drivers);
        if(selectedDriver.isAvailable(startTime)) {
            int distance = Math.abs(pickup - drop);
            int fare = FareEngine.fare(30, ridetype, pickup, drop);

            Trip trip = new Trip(tripid, custId, selectedDriver.driverId, pickup, drop, "Accepted", fare, startTime, endTime);
            trips.add(trip);

            System.out.println("Booking Confirmed.");
        }
        else {

            System.out.println("Booking not confirmed");
        }
    }
    public static void displayCabDetails()
    {
        for(Trip trip:trips)
        {
            System.out.println(trip);
            System.out.println();
        }
    }
}



