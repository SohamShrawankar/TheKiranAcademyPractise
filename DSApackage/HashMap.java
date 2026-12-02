
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        // 1. put() - add key-value pair
        map.put(101, "Rahul");
        map.put(102, "Aman");
        map.put(103, "Soham");

        // 2. get() - retrieve value using key
        System.out.println(map.get(102));

        // 3. containsKey()
        System.out.println(map.containsKey(101));

        // 4. containsValue()
        System.out.println(map.containsValue("Soham"));

        // 5. remove()
        map.remove(103);

        // 6. size()
        System.out.println(map.size());

        // 7. isEmpty()
        System.out.println(map.isEmpty());

        // 8. print entire map
        System.out.println(map);
    }
}

/*------------------JAVA UPDATES 2-12-2026--------------------------------*/
