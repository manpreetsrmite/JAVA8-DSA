package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class twoComparatortypesJava8 {

    public static void main(String[] args) {
        List<String> names= new ArrayList<>();
        names.add("RAM");
        names.add("JAM");
        names.add("TAM");
        names.add("KUMAR");
        names.add("SAM");

        System.out.println(names.stream().sorted(Comparator.comparing((String::length)).thenComparing((Comparator.naturalOrder()))).collect(Collectors.toList()));


    }

}
