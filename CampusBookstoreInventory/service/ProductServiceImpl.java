package service;

import dao.ProductDao;
import java.util.List;
import java.util.NoSuchElementException;
import model.Product;

public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;

    public ProductServiceImpl(ProductDao productDao) {
        if (productDao == null) {
            throw new IllegalArgumentException("ProductDao must not be null.");
        }
        this.productDao = productDao;
    }

    @Override
    public Product create(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null.");
        }
        validateSku(product.getSku());
        if (product.getName() == null || product.getName().isBlank()) {
            throw new IllegalArgumentException("Product name must not be null or blank.");
        }
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Product price must be greater than zero.");
        }
        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException("Product quantity must be zero or greater.");
        }
        if (productDao.findBySku(product.getSku()).isPresent()) {
            throw new IllegalStateException("Product with SKU '" + product.getSku() + "' already exists.");
        }
        return productDao.save(product);
    }

    @Override
    public Product getRequired(String sku) {
        validateSku(sku);
        return productDao.findBySku(sku)
                .orElseThrow(() -> new NoSuchElementException("Product not found for SKU '" + sku + "'."));
    }

    @Override
    public List<Product> list() {
        return productDao.findAll();
    }

    @Override
    public Product restock(String sku, int quantityToAdd) {
        validateSku(sku);
        if (quantityToAdd <= 0) {
            throw new IllegalArgumentException("Restock quantity must be greater than zero.");
        }
        Product existing = getRequired(sku);
        existing.setQuantity(existing.getQuantity() + quantityToAdd);
        return productDao.save(existing);
    }

    @Override
    public Product purchase(String sku, int quantityToBuy) {
        validateSku(sku);
        if (quantityToBuy <= 0) {
            throw new IllegalArgumentException("Purchase quantity must be greater than zero.");
        }
        Product existing = getRequired(sku);
        if (quantityToBuy > existing.getQuantity()) {
            throw new IllegalStateException(
                    "Insufficient stock for SKU '" + sku + "'. Available: " + existing.getQuantity()
                            + ", Requested: " + quantityToBuy + ".");
        }
        existing.setQuantity(existing.getQuantity() - quantityToBuy);
        return productDao.save(existing);
    }

    @Override
    public boolean delete(String sku) {
        validateSku(sku);
        return productDao.deleteBySku(sku);
    }

    private void validateSku(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU must not be null or blank.");
        }
    }
}