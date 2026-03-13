package week1week2;

public class ParkingLotOpenAddressing {

    String[] table=new String[10];

    int hash(String p){
        return Math.abs(p.hashCode())%table.length;
    }

    public int park(String p){

        int i=hash(p);

        while(table[i]!=null)
            i=(i+1)%table.length;

        table[i]=p;

        return i;
    }

    public static void main(String[] args){

        ParkingLotOpenAddressing p=new ParkingLotOpenAddressing();

        System.out.println(p.park("ABC123"));
        System.out.println(p.park("XYZ999"));

    }
}