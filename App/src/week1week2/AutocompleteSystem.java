package week1week2;

import java.util.*;

public class AutocompleteSystem {

    HashMap<String,Integer> queries=new HashMap<>();

    public void add(String q){

        queries.put(q,queries.getOrDefault(q,0)+1);

    }

    public List<String> search(String p){

        List<String> res=new ArrayList<>();

        for(String q:queries.keySet())

            if(q.startsWith(p))
                res.add(q);

        return res;
    }

    public static void main(String[] args){

        AutocompleteSystem a=new AutocompleteSystem();

        a.add("java tutorial");
        a.add("java hashmap");

        System.out.println(a.search("jav"));

    }
}