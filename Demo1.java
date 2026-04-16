import java.util.HashMap;

class Demo1{

    public static void main(String[] args) {
        
        HashMap<Integer,String> map = new HashMap<>();

        map.put(1, "Rahul");
        map.put(3, "Pawan");
        map.put(2, "Kiran");
        map.put(5, "Shivam");
        map.put(4, "Shubham");

        System.out.println(map);

        System.out.println(map.get(3));

        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Rahul"));
        System.out.println(map.keySet());
        

        
    }
}