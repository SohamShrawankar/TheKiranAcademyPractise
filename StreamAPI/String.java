package StreamAPI;

import java.util.*;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args){

        List<String> arr = Arrays.asList(
                "Soham", "Advait", "Aryan", "Tauhid",
                "Amit", "Aniket", "Rahul", "Advait"
        );

        arr.stream()
                .filter(name -> name.startsWith("A"))
                .distinct()
                .map(name -> name.toUpperCase())
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(System.out::println);
    }
}
