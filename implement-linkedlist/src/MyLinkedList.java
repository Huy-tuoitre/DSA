public class MyLinkedList<E> {
    private int numNodes = 0;
    private Node head;

    public MyLinkedList(Object data) {
        head = new Node(data);
        numNodes++;
    }

    private class Node {
        private Node next;
        private Object data;

        public Node(Object data) {
            this.data = data;
        }

        public Object getData() {
            return this.data;
        }
    }

    public void add(int index, E element) {

        Node temp = head;
        for (int i = 0; i < index - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        Node newNode = new Node(element);
        newNode.next = temp.next;
        temp.next = newNode;
        numNodes++;
    }

    public void addFirst(E e) {
        Node newNode = new Node(e);
        newNode.next = head;
        head = newNode;
        numNodes++;
    }

    public void addLast(E e) {
        Node temp = head;
        Node newNode = new Node(e);
        if (temp == null) {
            head = newNode;
        } else {
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

        numNodes++;
    }

    public E remove(int index) {
        Node temp = head;
        if (temp == null) return (E) temp;
        else {
            for (int i = 0; i < index - 1 && temp.next != null; i++) {
                temp = temp.next;
            }
            Node deleteNode = temp.next;
            temp.next = temp.next.next;
            numNodes--;
            return (E) deleteNode;
        }

    }

    public Object remove(Object o) {
        Node temp = head;
        if (temp == null) {
            return null;
        }
        if (temp.data.equals(o)) {
            head = head.next;
            numNodes--;
            return temp;
        }
        while (temp.next != null) {
            if (temp.next.data.equals(o)) {
                temp.next = temp.next.next;
                numNodes--;
                break;
            }
            temp = temp.next;
        }
        return temp;
    }

    public int size() {
        return numNodes;
    }

    public MyLinkedList<E> clone() {
        if (numNodes == 0) return new MyLinkedList<>(null);

        MyLinkedList<E> temp = new MyLinkedList<>(head.data);
        Node holder = head.next;
        while (holder != null) {
            temp.addLast((E) holder.data);
            holder = holder.next;
        }
        return temp;
    }

    public boolean contains(E o) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.equals(o)) return true;
            temp = temp.next;
        }
        return false;
    }

    public int indexOf(E o) {
        Node temp = head;
        for (int i = 0; i < numNodes; i++) {
            if (temp.data.equals(o)) return i;
            temp = temp.next;
        }
        return -1;
    }

    public E get(int index) {
        if (index < 0 || index >= numNodes) return null;
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return (E) temp.data;
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public E getFirst() {
        return (head != null) ? (E) head.data : null;
    }

    public E getLast() {
        if (head == null) return null;
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        return (E) temp.data;
    }
}
