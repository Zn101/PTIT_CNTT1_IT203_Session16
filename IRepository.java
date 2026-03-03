import java.util.List;

public interface IRepository<T> {
    boolean add(T item);

    void add(Product product);

    boolean removeById(String id);
    T findById(String id);
    List<T> findAll();
}