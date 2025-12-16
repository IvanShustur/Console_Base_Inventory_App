import entities.Product;
import entities.Supplier;
import service.ProductServiceImpl;
import view.ProductView;

public class ProductApp {
    public static void main(String[] args) {
//        ProductServiceImpl productServiceImpl = new ProductServiceImpl();
//        Supplier supplier1 = new Supplier( "Walmart", 59, "Deerfoot Trail");
//        productServiceImpl.addProduct(new Product("Milk", 78.5, 10005, "No lactose", supplier1));
//        productServiceImpl.addProduct(new Product("Yogurt", 35.4, 10004, "No lactose", supplier1));
////        serviceImpl.deleteProduct(10005);
//
//        Product product = new Product("Sour-cream", 48, 10002, "No lactose", supplier1);
//        productServiceImpl.updateProduct(10005,product);
//        System.out.println(productServiceImpl.getAllProduct());
//
//        System.out.println(productServiceImpl.getProductByID(10002));

       ProductServiceImpl productServiceImpl = new ProductServiceImpl();
        ProductView productView = new ProductView(productServiceImpl);
        productView.menu();
    }
}
