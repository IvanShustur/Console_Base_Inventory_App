package service;

import entities.Product;

import java.util.List;

public interface ProductService {
    void addProduct(Product product);
    void deleteProduct(int id);
    void updateProduct(int id, Product updatedProduct);
    Product getProductByID(int id);


    List<Product> searchProductByName(String productName);
    List<Product> getAllProduct();
}
