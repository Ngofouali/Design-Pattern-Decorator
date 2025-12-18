package com.icodi;

public class ChocolateDecorator extends CoffeeDecorator {

    public ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }

    public double getCost() {
        return super.getCost() + 100.0;
    }

    public String getDescription() {
        return super.getDescription() + ", + Chocolat";
    }
}
