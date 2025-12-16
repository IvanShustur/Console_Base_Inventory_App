package view;

import entities.Product;
import entities.Supplier;
import service.ProductService;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductView {
    private ProductService productService;

    ArrayList<Supplier> suppliers = new ArrayList<>();

    public ProductView(ProductService productService) {
        this.productService = productService;
        suppliers.add(new Supplier("Costco", 45, "Nigeria"));
        suppliers.add(new Supplier("Superstore", 98, "France"));


    }
    public void viewAllProduct(){
        for(Product p:productService.getAllProduct()){
            System.out.println(p.toString());
        }
    }


//    private String name;
//    private double price;
//    private int id;
//    private String description;
//    public Supplier supplier;
    public void addProduct(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Create a product: ");
        System.out.print("Type the name: ");
        String name = scanner.next();
        System.out.print("Type the Price: ");
//        String p = scanner.nextLine();
        double price = scanner.nextDouble();
        System.out.print("Type ID: ");
        int id = scanner.nextInt();
        System.out.print("Type description: ");
        String description = scanner.next();


        System.out.println("Choose suppliers: "+ suppliers);
        int supplierID = scanner.nextInt();

        Product product = new Product(name,price,id, description, suppliers.get(supplierID));


    }

    public void menu() {
        while (true) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter 1 - to view all Products");
            System.out.println("Enter 2 - to add a new product");
            System.out.println("Enter 3 - to delete a product");
            System.out.println("Enter 4 - to update a product");
            System.out.println("Enter 5 - to get a product by ID ");
            System.out.println("Enter 6 - to search product by name");

            System.out.println("Enter 0 - to quit");


            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                viewAllProduct();
            } else if (choice == 2) {

                addProduct();
            }
            else if (choice == 0){
                break;
            }
        }
    }
}
