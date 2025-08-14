package Inventory_System;

import java.util.List;

public class InventoryManager {
    List<Product> Products;

    public InventoryManager(List<Product> Products) {
        this.Products = Products;
    }

    public void addProduct(Product product) {
        if (product == null) {
            System.out.println("product connot be null");
        }
        Products.add(product);
        System.out.println("Product were succefully added");
    }
    public String searchproduct(String name)
    {
        for (Product product : Products) {
            if(product.getName().equals(name))
            {
                product.getDetails();
            }
        }
    }
    public String showallproduct() {
        for (Product product : Products) {
            return product.getDetails();
        }
        return null;
    }

    public void updatestockquantity(String name, int qty) {
        for (Product product : Products) {
            if (product.getName().equals(name)) {
                product.setQty(qty);
                System.out.println(product.getName() + "'s new quantity was set");
            }

        }
        System.out.println("no such product was found ");

    }

    public void makeoutOfStock(String name) {
        for (Product product : Products) {
            if (product.getName().equals(name)) {
                product.setQty(0);
                System.out.println(product.getName() + " is out of stock now");
            }
        }
        System.out.println("no such product was found ");
    }

    public void search(String name) {
        for (Product product1 : Products) {
            if (product1.getName().equals(name)) {
                System.out.println(product1.getDetails());

            }
        }
        System.out.println("No such product was found");
    }

    public String StringremoveProduct(String name) {
        for (Product product1 : Products) {
            if (product1.getName().equals(name)) {
                Products.remove(product1);
                return "the given product was removed";
            }
        }
        return "give product name was not found";
    }


}
