public class Main {
    public static void main(String[] args) {
        SimpleHashMap<Integer, String> map = new SimpleHashMap<>();
        System.out.println("Map size before: " + map.size());
        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");
        System.out.println("Map size after: " + map.size());
        System.out.println(map.get(1));
        System.out.println("Removed: " + map.remove(1));
        System.out.println(map.get(1));
    }
}