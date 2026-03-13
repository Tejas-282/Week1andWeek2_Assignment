package week1week2;

import java.util.*;

public class PlagiarismDetectionSystem {

    HashMap<String,Set<String>> index = new HashMap<>();

    public void addDocument(String id,String text){

        String[] w=text.split(" ");

        for(int i=0;i<w.length-2;i++){

            String gram=w[i]+" "+w[i+1]+" "+w[i+2];

            index.putIfAbsent(gram,new HashSet<>());
            index.get(gram).add(id);
        }
    }

    public void check(String text){

        String[] w=text.split(" ");
        int match=0;

        for(int i=0;i<w.length-2;i++){

            String gram=w[i]+" "+w[i+1]+" "+w[i+2];

            if(index.containsKey(gram))
                match++;

        }

        System.out.println("Matches "+match);
    }

    public static void main(String[] args){

        PlagiarismDetectionSystem p = new PlagiarismDetectionSystem();

        p.addDocument("doc1","this is plagiarism detection example");

        p.check("this is plagiarism example");

    }
}