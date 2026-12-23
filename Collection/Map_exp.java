import java.util.Map;
import java.util.HashMap;

// Map = Key - Value pair, no duplicates, not sorted

public class Map_exp{
    public static void main(String args[]){
        Map <String, Integer> students = new HashMap<>(); // hashtable can also be used, it is synchronized(multi-threaded) but slower than HashMap
        students.put("Srijan", 1);
        students.put("Saurabh", 2); 
        students.put("Siddharth", 3);
        students.put("Satyam", 4);
        students.put("Srijan", 5); // duplicate key, value will be updated

        //System.out.println(students);

        /*for(Map.Entry<String, Integer> entry : students.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }*/
// we can use values() to get all the values in the map
        System.out.println(students.values()); // returns all the values in the map
        System.out.println(students.keySet()); // returns all the keys in the map
        for(String key : students.keySet()){
            System.out.println(key + " : " + students.get(key));
        }
    }
}