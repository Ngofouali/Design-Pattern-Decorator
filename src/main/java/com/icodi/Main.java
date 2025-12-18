package com.icodi;

public class Main {
    public static void main(String[] args) {

        System.out.println("==== DESIGN PATTERN DECORATOR ===");
        System.out.println("Commande de différents types de café avec ajouts\n");

        System.out.println("=== CAFE SIMPLE ===");
        Coffee simpleCoffee = new SimpleCoffee();
        System.out.println("1. " + simpleCoffee.getDescription() + " - Coût : " + simpleCoffee.getCost() + "F CFA\n");

        System.out.println("=== CAFE AVEC DU LAIT ===");
        Coffee milkCoffee = new MilkDecorator(new SimpleCoffee());
        System.out.println("2. " + milkCoffee.getDescription() + " - Coût : " + milkCoffee.getCost() + "F CFA\n");

        System.out.println("=== CAFE AVEC CHOCOLAT ET DU LAIT ===");
        Coffee chocolateMilkCoffee = new ChocolateDecorator(new MilkDecorator(new SimpleCoffee()));
        System.out.println("3. " + chocolateMilkCoffee.getDescription() + " - Coût : " + chocolateMilkCoffee.getCost() + "F CFA");
    }
}