package Inventory_System;

import Inventory_System.interfaces.Product;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class InventoryManager {
    private Map<String ,Product> inventory;
    public void addProduct(String type,String name,int price,int qtz,Object... args)
    {
        Product product=new productFactory().createClass(type, name, price, args);
        inventory.put(type,product);
        System.out.println("product "+name +"was added");
    }

    public void removeProduct(String name)
    {
        if(inventory.remove(name)!=null) {System.out.println("the product "+name +"was removed");}
        else{System.out.println("name was product was not found");}

    }
    public void showaallProduct()
    {
        for(Product product:inventory.values())
        {
            System.out.println(product.display());
        }
    }

    public void searchProduct(String name)
    {
        Product product=inventory.get(name);
        if(product!=null)
        {
            System.out.println(product.display());
        }
        else{
            System.out.println("give product was not found");
        }

    }


}
