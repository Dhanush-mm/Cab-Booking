 class FareEngine {
     int baseFare;
     int perKmRate;
     int perMinRate;
     int surgeMultiplier;

     public FareEngine(int baseFare, int perKmRate, int perMinRate, int surgeMultiplier) {
         this.baseFare = baseFare;
         this.perKmRate = perKmRate;
         this.perMinRate = perMinRate;
         this.surgeMultiplier = surgeMultiplier;
     }
     public static int fare(int baseFare,String ridetype,char pickup,char drop)
     {
         int totalamount=0;
         int distance=Math.abs(pickup-drop);
         if(distance>=2)
         {
             totalamount+=30;
         }
         if(distance-2>0)
         {
             if(ridetype.equals("economy"))
             {
                 totalamount+=distance*12;
             }
             else if(ridetype.equals("premium"));
             {
                 totalamount+=distance*18;
             }

             totalamount += distance * 20;


         }
         return totalamount;
     }
 }