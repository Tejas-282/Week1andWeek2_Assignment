package week1week2;

import java.util.*;

public class FlashSaleInventoryManager {

    HashMap<String,Integer> stock = new HashMap<>();
    Queue<Integer> waitingList = new LinkedList<>();

    public void addProduct(String id,int qty){
        stock.put(id,qty);
    }

    public synchronized String purchase(String id,int user){

        int s = stock.getOrDefault(id,0);

        if(s>0){
            stock.put(id,s-1);
            return "Success remaining "+(s-1);
        }

        waitingList.add(user);
        return "Added to waiting list "+waitingList.size();
    }

    public static void main(String[] args){

        FlashSaleInventoryManager inv = new FlashSaleInventoryManager();

        inv.addProduct("IPHONE15",3);

        System.out.println(inv.purchase("IPHONE15",101));
        System.out.println(inv.purchase("IPHONE15",102));
        System.out.println(inv.purchase("IPHONE15",103));
        System.out.println(inv.purchase("IPHONE15",104));

    }
}