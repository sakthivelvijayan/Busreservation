package busreservation;

import java.text.DateFormat;
import java.util.*;
import java.text.*;

public class Booking {
    String passangername;
    int busno;
    Date date;
    Booking() {
     Scanner s=new Scanner(System.in);
     System.out.print("enter the name");
     passangername = s.next();

     System.out.print("enter the busno");
     busno=s.nextInt();
     System.out.print("enter the date(dd-mm-yyyy)");
     String dateinput=s.next();
        SimpleDateFormat dateformat=new SimpleDateFormat("dd-MM-yyyy");
        try {
            date=dateformat.parse(dateinput);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    boolean isAvalable(ArrayList<Booking>bookings,ArrayList<Bus>buses){
        int capacity=0;
       for( Bus b:buses){
           if(b.Busno == busno)
           capacity=Bus.capacity;
       }
       int bookcount=0;
       for(Booking book:bookings){
           if(book.busno==busno && book.date.equals(date));
           bookcount++;
       }
       return capacity>bookcount?true:false;
    }
}
