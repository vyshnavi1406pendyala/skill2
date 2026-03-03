package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;
public class App {

	public static void main(String[] args) {
		ProductDAO dao = new ProductDAO();

        // INSERT
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 1200, 50);
        Product p3 = new Product("Keyboard", "Mechanical Keyboard", 3500, 30);

        dao.saveProduct(p1);
        dao.saveProduct(p2);
        dao.saveProduct(p3);

        // RETRIEVE
        Product product = dao.getProduct(1);
        if (product != null) {
            System.out.println("Product Found: " + product.getName());
        }

        // UPDATE
        dao.updateProduct(1, 72000, 8);

        // DELETE
        dao.deleteProduct(2);

        System.out.println("CRUD Operations Completed Successfully!");
    }
}

	


