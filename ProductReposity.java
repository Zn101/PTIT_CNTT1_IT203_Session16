import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public abstract class ProductReposity implements IRepository {
    private List<Product> productList;
    private Map<String, Product> productMap;

    public void ProductList() {
        productList = new ArrayList<>();
    }

    public void ProductMap() {
        productMap = new HashMap<>();
    }

    @Override
    public void add(Product product) {
        productList.add(product);
    }

    @Override
    public boolean removeById(String id) {
        return false;
    }

    @Override
    public Object findById(String id) {
        return null;
    }

    @Override
    public List findAll() {
        return List.of();
    }
}