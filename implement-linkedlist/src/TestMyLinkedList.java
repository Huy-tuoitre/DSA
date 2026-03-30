public class TestMyLinkedList {
    public static void main(String[] args) {
        System.out.println("=== KIỂM THỬ MYLINKEDLIST ===");
        MyLinkedList<Integer> list = new MyLinkedList<>(10);

        // Thêm phần tử
        list.addFirst(5);
        list.addLast(15);
        list.add(2, 12); // Thêm 12 vào vị trí index 2

        System.out.print("Danh sách hiện tại: ");
        list.printList();

        // Kiểm tra size và get
        System.out.println("Kích thước: " + list.size());
        System.out.println("Phần tử tại index 2: " + list.get(2));

        // Kiểm tra contains và indexOf
        System.out.println("Có chứa số 15 không? " + list.contains(15));
        System.out.println("Vị trí của số 12: " + list.indexOf(12));

        // Xóa phần tử
        list.remove(1); // Xóa phần tử tại vị trí 1
        System.out.print("Sau khi xóa tại index 1: ");
        list.printList();

        // Clone
        MyLinkedList<Integer> clonedList = list.clone();
        System.out.print("Danh sách sau khi clone: ");
        clonedList.printList();
    }
}
