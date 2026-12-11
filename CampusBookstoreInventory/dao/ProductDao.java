package dao;

import java.util.List;
import java.util.Optional;

import model.Product; // or whereever your Product object lives

public interface ProductDao {

    // Insert a new product or replace the product with the same SKU.
    public Product save(Product product);

    // Return Optional.empty() when the SKU does not exist.
    public Optional<Product> findBySku(String sku);

    // Return all products without exposing the backing collection.
    public List<Product> findAll();

    // Return true if a product was removed; otherwise return false.
    public boolean deleteBySku(String sku);
}