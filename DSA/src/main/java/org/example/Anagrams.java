package org.example;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Anagrams {
    static void main() {
        List<String> myList= new ArrayList<>();
        myList.add("RAM");
        myList.add("MAR");
        myList.add("DEAR");
        myList.add("RAED");


        List<List<String>> anagrams= anagramsDivider(myList);
        }

    private static List<List<String>> anagramsDivider(List<String> myList) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String,Integer> myMap= new HashMap<>();
        for(int i=0;i<myList.size();i++){
            char[] word= myList.get(i).toCharArray();
            Arrays.sort(word);
          String sortedWord= new String(word);
            if(myMap.get(sortedWord)==null){
                myMap.put(sortedWord,result.size());
                List<String> sublist = new ArrayList<>();
                //sublist.add(myList.get(i));
                result.add(sublist);
            }
            result.get(myMap.get(sortedWord)).add(myList.get(i));
        }

System.out.println(result);

        return result;
    }
}

