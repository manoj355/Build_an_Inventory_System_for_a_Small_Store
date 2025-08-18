package Inventory_System;

import Inventory_System.interfaces.Product;

public class phone implements Product {
    private String name;
    private int price;
    private int storage;
    private int id_number;

    public phone(String name,int price, int storage,int id_number)
    {
        this.name=name;
        this.price=price;
        this.storage=storage;
        this.id_number=id_number;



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
    @Override
    public int getPrice()
    {
        return this.price;
    }

    public void setPrice(int Price)
    {
        this.price=price;
    }
    @Override
    public int getqty()
    {
        return this.price;
    }
    public void setQty()

    {
        this.price=price;
    }
    @Override
    public String display()
    {
        return "Name of the book is "+getName()+" and the price is "+getPrice();
    }
    public int getStorage()
    {
        return this.storage;
    }
    public void setStorage(int storage)
    {
        this.storage=storage;
    }
}
