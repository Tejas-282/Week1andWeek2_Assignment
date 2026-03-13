package week1week2;

import java.util.*;

public class DistributedRateLimiter {

    HashMap<String,Integer> requests=new HashMap<>();
    int limit=5;

    public boolean allow(String client){

        int r=requests.getOrDefault(client,0);

        if(r>=limit)
            return false;

        requests.put(client,r+1);

        return true;
    }

    public static void main(String[] args){

        DistributedRateLimiter r=new DistributedRateLimiter();

        for(int i=0;i<7;i++)
            System.out.println(r.allow("client1"));

    }
}