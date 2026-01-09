package org.example.patterns.factory;

public class ProductFactory {
    public static Product create(String type){
        if("A".equalsIgnoreCase(type)){
            return new ConcreteProductA();
        }else if ("B".equalsIgnoreCase(type)){
            return new ConcreteProductB();
        }
        throw new IllegalArgumentException("Unknown product type: " + type);
    }
}
