package org.example;

import java.util.ArrayList;
import java.util.List;

public class ReverseSentence {
    static void main() {
    String sentence="Name is Manpreet";
    char[] sentenceChar= sentence.toCharArray();
    String reversed=reverseTheSentence(sentenceChar);





    }

    private static String reverseTheSentence(char[] sentenceChar) {

        reverseCharchterArray(sentenceChar,0,sentenceChar.length-1);
        System.out.println(sentenceChar);
       int start=0;
       for(int end=1;end<=sentenceChar.length;end++){
           if(end==sentenceChar.length ||sentenceChar[end]==' '){
               reverseCharchterArray(sentenceChar,start,end-1);
               start=end+1;
           }
       }

        System.out.println(sentenceChar);


        return null;
    }

    private static void reverseCharchterArray(char[] sentenceChar,int startIndex, int endIndex) {
     while(startIndex<endIndex){
         char temp= sentenceChar[startIndex];
         sentenceChar[startIndex]=sentenceChar[endIndex];
         sentenceChar[endIndex]=temp;
         startIndex++;
         endIndex--;
     }


    }


}
