

public class MyListTest {
    public static void main(String[] args) {
        MyList<String> list = new MyList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");

        System.out.println("\n--- Test 4: Remove ---");
        String removed = list.remove(1); // Xóa Banana
        System.out.println("Removed element: " + removed);
        System.out.println("New size: " + list.size());
        System.out.println("Element at index 1 (expected Orange): " + list.get(1));

    }
}
