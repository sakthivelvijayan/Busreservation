package busreservation;

public class Bus {
    public int Busno;
    boolean Ac;
    static int capacity;
    Bus (int Busno,boolean Ac,int cap){
    this.Busno=Busno;
    this.Ac=Ac;
    this.capacity=cap;
    }
  void  displaybusinfo(){
       System.out.println("Busno: "+Busno +" Ac: "+Ac+" capacity: "+capacity);
    }
}
