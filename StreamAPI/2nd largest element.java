package StreamAPI;

import java.util.*;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args){

        List<Integer> arr = Arrays.asList(45, 12, 78, 34, 78, 56, 45, 90, 90);

        Collections Compartor = null;
        arr.stream()
                .distinct()
                .sorted(Compartor.reverseOrder())
                .skip(1)
                .forEach(System.out::println);
        System.out.println("The second highest number is : " + arr.stream().get(0)) ;
    }
}
