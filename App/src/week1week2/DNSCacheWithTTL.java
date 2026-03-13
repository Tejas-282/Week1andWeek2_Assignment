package week1week2;

import java.util.*;

class Entry{
    String ip;
    long expiry;

    Entry(String ip,long ttl){
        this.ip=ip;
        expiry=System.currentTimeMillis()+ttl*1000;
    }
}

public class DNSCacheWithTTL {

    HashMap<String,Entry> cache = new HashMap<>();

    public String resolve(String domain){

        if(cache.containsKey(domain)){

            Entry e = cache.get(domain);

            if(System.currentTimeMillis()<e.expiry)
                return "Cache HIT "+e.ip;

        }

        String ip="192.168.1."+new Random().nextInt(255);

        cache.put(domain,new Entry(ip,5));

        return "Cache MISS "+ip;
    }

    public static void main(String[] args){

        DNSCacheWithTTL dns = new DNSCacheWithTTL();

        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));

    }
}