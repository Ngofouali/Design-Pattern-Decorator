package com.icodi;

public class MilkDecorator extends CoffeeDecorator{

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    public double getCost() {
        return super.getCost() + 25.0;
    }

    public String getDescription() {
        return super.getDescription() + ", + Lait";
    }
}
