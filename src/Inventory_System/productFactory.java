package Inventory_System;

import Inventory_System.interfaces.Product;

public class productFactory {
    public Product createClass(String type, String name, int price, Object... args)
    {
        switch (type)
        {
            case "book":
                return new Books(name,price,(int) args[0]);

            case "phone":
                return new phone(name,price,(int) args[0],(int) args[1]);


            default:
                throw new IllegalArgumentException("unknow type only books and phone only available : "+type);

        }
    }
}
