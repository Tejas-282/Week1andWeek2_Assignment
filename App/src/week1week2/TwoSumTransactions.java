package week1week2;

import java.util.*;

public class TwoSumTransactions {

    public void twoSum(int[] arr,int target){

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<arr.length;i++){

            int c=target-arr[i];

            if(map.containsKey(c))
                System.out.println("Pair "+c+" "+arr[i]);

            map.put(arr[i],i);
        }
    }

    public static void main(String[] args){

        TwoSumTransactions t=new TwoSumTransactions();

        int[] arr={500,300,200};

        t.twoSum(arr,500);

    }
}