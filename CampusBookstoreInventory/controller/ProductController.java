package controller;

import java.util.List;
import java.util.NoSuchElementException;
import model.Product;
import service.ProductService;

public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    public ProductController(ProductService productService) {
        if (productService == null) {
            throw new IllegalArgumentException("ProductService must not be null.");
        }
        this.productService = productService;
        this.productMapper = new ProductMapper();
    }

    public String handleCreate(CreateProductRequest request) {
        try {
            validateCreateRequest(request);
            Product product = productMapper.toProduct(request);
            Product created = productService.create(product);
            return "Created product -> " + created;
        } catch (IllegalArgumentException | IllegalStateException e) {
            return "Create failed: " + e.getMessage();
        }
    }

    public String handleGet(String sku) {
        try {
            Product product = productService.getRequired(sku);
            return "Product details -> " + product;
        } catch (IllegalArgumentException | NoSuchElementException e) {
            return "Retrieve failed: " + e.getMessage();
        }
    }

    public String handleList() {
        List<Product> products = productService.list();
        if (products.isEmpty()) {
            return "No products available in inventory.";
        }
        StringBuilder sb = new StringBuilder("Inventory List:");
        for (Product product : products) {
            sb.append(System.lineSeparator()).append("  - ").append(product);
        }
        return sb.toString();
    }

    public String handleRestock(String sku, int quantityToAdd) {
        try {
            Product updated = productService.restock(sku, quantityToAdd);
            return "Restocked SKU '" + updated.getSku() + "'. Updated quantity: " + updated.getQuantity();
        } catch (IllegalArgumentException | NoSuchElementException e) {
            return "Restock failed: " + e.getMessage();
        }
    }

    public String handlePurchase(String sku, int quantityToBuy) {
        try {
            Product updated = productService.purchase(sku, quantityToBuy);
            return "Purchased " + quantityToBuy + " unit(s) of SKU '" + updated.getSku()
                    + "'. Remaining quantity: " + updated.getQuantity();
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException e) {
            return "Purchase failed: " + e.getMessage();
        }
    }

    public String handleDelete(String sku) {
        try {
            boolean removed = productService.delete(sku);
            if (removed) {
                return "Deleted product with SKU '" + sku + "'.";
            }
            return "Product with SKU '" + sku + "' was not found.";
        } catch (IllegalArgumentException e) {
            return "Delete failed: " + e.getMessage();
        }
    }

    private void validateCreateRequest(CreateProductRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request must not be null.");
        }
        if (request.getSku() == null || request.getSku().isBlank()) {
            throw new IllegalArgumentException("SKU must not be null or blank.");
        }
        if (request.getName() == null || request.getName().isBlank()) {
            throw new IllegalArgumentException("Product name must not be null or blank.");
        }
        if (request.getPrice() == null || request.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must not be null and must be greater than zero.");
        }
        if (request.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity must be zero or greater.");
        }
    }
}