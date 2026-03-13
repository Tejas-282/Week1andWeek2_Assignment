package week1week2;

import java.util.*;

public class RealTimeAnalyticsDashboard {

    HashMap<String,Integer> views=new HashMap<>();

    public void process(String page){

        views.put(page,views.getOrDefault(page,0)+1);

    }

    public void showTop(){

        views.entrySet()
                .stream()
                .sorted((a,b)->b.getValue()-a.getValue())
                .forEach(System.out::println);

    }

    public static void main(String[] args){

        RealTimeAnalyticsDashboard a=new RealTimeAnalyticsDashboard();

        a.process("/news");
        a.process("/news");
        a.process("/sports");

        a.showTop();

    }
}