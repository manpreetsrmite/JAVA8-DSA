package org.example;

import java.util.Arrays;

public class secondLargestWord {
    /**
     * Find the second-largest word (by character length) in a given string.
     *
     * <p>Example: <br>
     * Input: "I am interested123455 to grow in my organization" <br>
     * Output: "organization" <br>
     * Explanation: "interested123455" is the longest (16 chars); "organization" is second (12 chars).
     */
    public static void main(String[] args) {

        String input= "I am interested123455 to grow in my organization";

        String result=  Arrays.stream(input.split(" ")).
                sorted((a,b)->b.length()-a.length()).skip(1).findFirst().get();
        System.out.println(result);
    }
}
