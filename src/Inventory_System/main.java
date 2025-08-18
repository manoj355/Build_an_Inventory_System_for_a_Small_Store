package Inventory_System;

import Inventory_System.interfaces.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String args[])
    {
        InventoryManager inventoryManager=new InventoryManager();
        Scanner sc=new Scanner(System.in);
        while(true)

        {
            System.out.println("1 - Add porduct");
            System.out.println("2 - Search product");
            System.out.println("3 - Remove");
            System.out.println("4 - Show all product");
            System.out.println("5 - Exit");

            System.out.println("\n");
            System.out.println("Enter the number");
            int n=sc.nextInt();
            switch (n)
            {
                case 1:
                    System.out.print("Enter the type of the product ");
                    String type=sc.next();
                    System.out.print("Enter the name of the product ");
                    String name=sc.next();
                    System.out.println();
                    System.out.print("Enter the price of the product");
                    int price=sc.nextInt();
                    System.out.println();
                    System.out.print("Enter the quantity");
                    int quatity=sc.nextInt();
                    System.out.println();
                    if(type.equals("book"))
                    {
                        System.out.println("Enter the pages count ");
                        int count=sc.nextInt();

                        inventoryManager.addProduct(type,name,price,count);
                        System.out.println("new product were added");
                    }
                    else{
                        System.out.println("Enter the storage capacity ");
                        int storage= sc.nextInt();
                        System.out.println("Enter the product id ");
                        int id=sc.nextInt();
                        inventoryManager.addProduct(type,name,price,storage,id);
                    }
                    break;



                case 2:
                    System.out.println("enter the name of the product");
                    String name2=sc.next();
                    inventoryManager.searchProduct(name2);
                    break;

                case 3:
                    System.out.println("enter the name of the product");
                    String name1=sc.next();
                    inventoryManager.removeProduct(name1);
                    break;

                case 4:
                    inventoryManager.showaallProduct();
                    break;
                case 5:
                    sc.close();
                    return;




            }
        }
    }
}
