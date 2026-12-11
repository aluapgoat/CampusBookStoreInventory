package dao;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import model.Product;

public class InMemoryProductDao implements ProductDao {

    private final Map<String, Product> storage = new LinkedHashMap<>();

    @Override
    public Product save(Product product) {
        Product copy = new Product(product);
        storage.put(copy.getSku(), copy);
        return new Product(copy);
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        Product found = storage.get(sku);
        if (found == null) {
            return Optional.empty();
        }
        return Optional.of(new Product(found));
    }

    @Override
    public List<Product> findAll() {
        List<Product> result = new ArrayList<>();
        for (Product product : storage.values()) {
            result.add(new Product(product));
        }
        return result;
    }

    @Override
    public boolean deleteBySku(String sku) {
        return storage.remove(sku) != null;
    }
}