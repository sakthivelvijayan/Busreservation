package busreservation;
import java.util.*;

public class Busdemo {
    public static void main(String []args) {
        ArrayList<Bus>buses=new ArrayList<Bus>();
        ArrayList<Booking>bookings=new ArrayList<Booking>();
        buses.add(new Bus(1,true,45));
        buses.add(new Bus(2,false,50));
        buses.add(new Bus(3,true,60));


      int useropi =1;
      Scanner s=new Scanner(System.in);
        for(Bus b:buses){
            b.displaybusinfo();
        }

      while(useropi==1) {

          System.out.println("Enter 1 to booking 2 to exit");
          useropi=s.nextInt();
          if(useropi==1){
             Booking booking = new Booking();

             if(booking.isAvalable(bookings,buses)){
                 bookings.add(booking);
                 System.out.println("your are booked");
             }
             else
                 System.out.println("try another date are bus");
          }
      }
    }
}
