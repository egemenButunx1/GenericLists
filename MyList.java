public class MyList<T> {
    private T[] elements;
    private int size = 0;
    private int capacity;

    // Varsayılan kapasite
    private static final int DEFAULT_CAPACITY = 10;

    // Boş constructor → kapasite 10
    public MyList() {
        this.capacity = DEFAULT_CAPACITY;
        this.elements = (T[]) new Object[capacity];
    }

    // Parametreli constructor
    public MyList(int capacity) {
        this.capacity = capacity;
        this.elements = (T[]) new Object[capacity];
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public void add(T data) {
        if (size == capacity) {
            increaseCapacity();
        }
        elements[size++] = data;
    }

    private void increaseCapacity() {
        capacity *= 2;
        T[] newElements = (T[]) new Object[capacity];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[i];
        }
        elements = newElements;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        return elements[index];
    }

    public T remove(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        T removed = elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = null;
        size--;
        return removed;
    }

    public T set(int index, T data) {
        if (index < 0 || index >= size) {
            return null;
        }
        T old = elements[index];
        elements[index] = data;
        return old;
    }

    @Override
    public String toString() {
        if (size == 0) return "[]";

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i != size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public int indexOf(T data) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == null && data == null) return i;
            if (elements[i] != null && elements[i].equals(data)) return i;
        }
        return -1;
    }

    public int lastIndexOf(T data) {
        for (int i = size - 1; i >= 0; i--) {
            if (elements[i] == null && data == null) return i;
            if (elements[i] != null && elements[i].equals(data)) return i;
        }
        return -1;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public T[] toArray() {
        T[] newArr = (T[]) new Object[size];
        for (int i = 0; i < size; i++) {
            newArr[i] = elements[i];
        }
        return newArr;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }

    public MyList<T> sublist(int start, int finish) {
        if (start < 0 || finish > size || start > finish) {
            return null;
        }
        MyList<T> subList = new MyList<>(finish - start);
        for (int i = start; i < finish; i++) {
            subList.add(elements[i]);
        }
        return subList;
    }

    public boolean contains(T data) {
        return indexOf(data) != -1;
    }
}
