package week1week2;

import java.util.*;

public class UsernameAvailabilityChecker {

    HashMap<String,Integer> users = new HashMap<>();
    HashMap<String,Integer> attempts = new HashMap<>();

    public boolean checkAvailability(String username){
        attempts.put(username,attempts.getOrDefault(username,0)+1);
        return !users.containsKey(username);
    }

    public List<String> suggestAlternatives(String username){
        List<String> list = new ArrayList<>();
        list.add(username+"1");
        list.add(username+"2");
        list.add(username.replace("_","."));
        return list;
    }

    public static void main(String[] args){

        UsernameAvailabilityChecker system = new UsernameAvailabilityChecker();

        system.users.put("john_doe",1);

        System.out.println(system.checkAvailability("john_doe"));
        System.out.println(system.suggestAlternatives("john_doe"));

    }
}