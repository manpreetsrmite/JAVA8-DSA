package org.example;

import java.util.List;
import java.util.stream.Collectors;

public class JoiningCommaSeperated {
    public static void main(String[] args) {

        List<Character> listOfCharacters =
                List.of(
                        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q',
                        'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z');


        System.out.println(
                listOfCharacters.stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(""))
        );

    }
}
