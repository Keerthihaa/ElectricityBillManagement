
import java.util.ArrayList;

public class GenericRepository<T> {

    private ArrayList<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public ArrayList<T> getAll() {
        return new ArrayList<>(items);
    }

    public T getByIndex(int index) {
        return items.get(index);
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
