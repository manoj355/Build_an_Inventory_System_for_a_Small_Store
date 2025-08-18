package Inventory_System;

import Inventory_System.interfaces.Product;


public class Books implements Product {
    private String name;
    private int price;
    private int pages;
    private int qtz;

    public Books(String name,int price,int pages)
    {
        this.name=name;
        this.price=price;
        this.pages=pages;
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
        return this.qtz;
    }
    public void setQty()

    {
        this.qtz=qtz;
    }
    @Override
    public String display()
    {
        return "Name of the book is "+getName()+" and the price is "+getPrice();
    }
    public int getpages()
    {
        return this.pages;
    }
    public void setPages(int pages)
    {
        this.pages=pages;
    }







}
