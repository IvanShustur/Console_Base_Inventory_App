package service;

import entities.Product;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    List<Product> productList = new ArrayList<>();


    @Override
    public void addProduct(Product product) {
        productList.add(product);
    }

    @Override
    public void deleteProduct(int id) {
        Iterator<Product> itr = productList.listIterator();
        while (itr.hasNext()) {
            if (itr.next().getId() == id) {
                itr.remove();
            }
        }
    }

    @Override
    public void updateProduct(int id, Product updatedProduct) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                productList.set(i, updatedProduct);
            }

        }

    }

    @Override
    public Product getProductByID(int id) {
        for (Product i : productList){
            if (i.getId() == id){
                return i;
            }
        }
        return null;
    }


    @Override
    public List<Product> searchProductByName(String productName) {
        List<Product> allProduct = new ArrayList<>();
        for (Product prod : productList) {
            if (prod.getName().equalsIgnoreCase(productName)) {
                allProduct.add(new Product(prod.getName(), prod.getPrice(), prod.getId(), prod.getDescription(),
                        prod.getSupplier()));
            }

        }
        return allProduct;
    }

    @Override
    public List<Product> getAllProduct() {
        return productList;
    }
}


