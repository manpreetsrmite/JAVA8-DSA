package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseStringJava8 {
    public static void main(String[] args) {

        var input = "Hello world This is a test";

        List<String> myList = Arrays.asList(input.split(" "));

        String result=  myList.reversed().stream().map(StringBuilder::new).map(StringBuilder::reverse).collect(Collectors.joining(" "));

        System.out.println(result);
    }
}
