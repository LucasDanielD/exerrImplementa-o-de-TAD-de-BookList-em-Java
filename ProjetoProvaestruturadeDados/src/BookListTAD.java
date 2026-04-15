public interface BookListTAD {
    void add(int bookId);
    void addAt(int index, int bookId);
    int remove(int index);
    boolean removeById(int bookId);
    int get(int index);
    int indexOf(int bookId);
    boolean contains(int bookId);
    int size();
    boolean isEmpty();
    void clear();
}
