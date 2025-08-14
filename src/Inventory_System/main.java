package Inventory_System;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String args[])
    {
        List<Product> products=new ArrayList<>();
        InventoryManager inventoryManager=new InventoryManager(products);

        Scanner sc=new Scanner(System.in);
        while(true)
        {
            System.out.println("1 for add product ");
            System.out.println("2 for show all the porduct ");
            System.out.println("3 update the product's quantity ");
            System.out.println("4 make out of stock");
            System.out.println("5 search the product");
            System.out.println("6 delete the product ");
            System.out.println("7 exit ");
            int n= sc.nextInt();
            switch (n) {
                case 1:
                    System.out.print("Enter the name of the product ");
                    String name = sc.next();
                    System.out.print("Enter the price");
                    int price = sc.nextInt();
                    System.out.print("Enter the quantity ");
                    int quantity = sc.nextInt();
                    inventoryManager.addProduct(new Product(name, price, quantity));
                    break;
                case 2:
                    System.out.println(inventoryManager.showallproduct());
                    break;

                case 3:
                    System.out.println(inventoryManager.showallproduct());
                    inventoryManager.updatestockquantity(sc.next(), sc.nextInt());
                    break;

                case 4:
                    System.out.println(inventoryManager.showallproduct());
                    inventoryManager.makeoutOfStock(sc.next());
                    break;

                case 5:
                    inventoryManager.searchproduct(sc.next());
                    break;

                case 6:
                    System.out.println(inventoryManager.showallproduct());
                    inventoryManager.StringremoveProduct(sc.next());
                    break;
                case 7:
                    sc.close();
                    return;

            }
        }
    }
}
