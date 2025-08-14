package Inventory_System;

import Inventory_System.interfaces.dispalyDetails;
import Inventory_System.interfaces.getName;
import Inventory_System.interfaces.getPrice;
import Inventory_System.interfaces.getqty;

public class Product implements getName, getPrice , getqty , dispalyDetails
{

    private String name;
    private int price;
    private int qty;

    public Product(String name, int price,int qty)
    {
        this.name=name;
        this.price=price;
        this.qty=qty;
    }

    @Override
    public String getName()
    {
        return this.name;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public void setPrice(int price)
    {
        this.price=price;
    }
    @Override
    public int getPrice()
    {
        return this.price;
    }
    @Override
    public int getqty()
    {
        return this.qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
    @Override
    public String getDetails()
    {
        return "name is "+getName()+" price is "+getPrice()+" quantity is "+getqty();
    }
}
