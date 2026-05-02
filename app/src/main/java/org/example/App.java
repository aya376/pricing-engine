package org.example;

public class App {
    public static void main(String[] args) {
        PricingEngine engine = new PricingEngine();

        double subtotal = engine.calculateSubtotal(1000, 2, 2000, 1);
        double discount = engine.calculateDiscount(subtotal);
        double tax = engine.calculateTax(subtotal, discount);
        double finalPrice = engine.calculateFinalPrice(subtotal, discount, tax);

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Tax: " + tax);
        System.out.println("Final Price: " + finalPrice);
    }
}
