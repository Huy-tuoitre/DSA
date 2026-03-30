public class MyList<E> {
    private int size = 0;
    static final int DEFAULT_CAPACITY = 10;
    public Object elements[];


    public MyList() {
        elements = new Object[DEFAULT_CAPACITY];
    }

    public MyList(int capacity) {
        elements = new Object[capacity];
    }

    public void ensureCapacity() {
        if (size == elements.length) {
            Object[] newElements = new Object[elements.length * 2];
            System.arraycopy(elements, 0, newElements, 0, size);
            elements = newElements;
        }
    }

    public boolean add(E e) {
        ensureCapacity();

        elements[size] = e;
        size++;

        return true;
    }

    public void add(int index, E element) {

        ensureCapacity();
        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = element;
        size++;
    }

    public E remove(int index) {
        E temp = (E) elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        size--;
        return temp;
    }

    public int size() {
        return size;
    }

    public MyList<E> clone() {
        MyList<E> cloneList = new MyList<>(elements.length);
        for (int i = 0; i < size; i++) {
            cloneList.elements[i] = elements[i];
        }
        cloneList.size = size;
        return cloneList;
    }

    public boolean contains(E o) {
        boolean isContains = false;
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(o)) {
                isContains = true;
                break;
            }
        }
        return isContains;
    }

    public int indexOf(E o) {
        int temp = -1;
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(o)) {
                temp = i;
                break;
            }
        }
        return temp;
    }

    public E get(int i) {

        return (E) elements[i];
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }
}
