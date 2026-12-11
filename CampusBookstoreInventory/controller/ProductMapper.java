package controller;

import model.Product;

public class ProductMapper {

    public Product toProduct(CreateProductRequest request) {
        return new Product(
                request.getSku(),
                request.getName(),
                request.getPrice(),
                request.getQuantity()
        );
    }
}