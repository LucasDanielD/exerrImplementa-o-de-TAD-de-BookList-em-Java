public class BookList implements BookListTAD {
    private int[] elements;
    private int size;
    private static final int INITIAL_CAPACITY = 10;

    public BookList() {
        this.elements = new int[INITIAL_CAPACITY];
        this.size = 0;
    }

    @Override
    public void add(int bookId) {
        ensureCapacity();
        elements[size++] = bookId;
    }

    @Override
    public void addAt(int index, int bookId) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        ensureCapacity();

        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = bookId;
        size++;
    }

    @Override
    public int remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        int removedElement = elements[index];

        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        size--;
        return removedElement;
    }



    private void ensureCapacity() {
        if (size == elements.length) {
            int[] newElements = new int[elements.length * 2];
            System.arraycopy(elements, 0, newElements, 0, size);
            elements = newElements;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int get(int index) {
        return elements[index];
    }

    @Override
    public int indexOf(int bookId) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == bookId) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public boolean contains(int bookId) {

        return indexOf(bookId) != -1;
    }

    @Override
    public void clear() {

        this.size = 0;
    }

    @Override
    public boolean removeById(int bookId) {
        int index = indexOf(bookId);
        if (index != -1) {
            remove(index);
            return true;
        }
        return false;
    }
}