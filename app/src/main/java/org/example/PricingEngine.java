package org.example;

public class PricingEngine {
    public double calculateSubtotal(double price1, int qty1, double price2, int qty2) {
        return price1 * qty1 + price2 * qty2;
    }

    public double calculateDiscount(double subtotal) {
        return subtotal * 0.10;
    }

    public double calculateTax(double subtotal, double discount) {
        return (subtotal - discount) * 0.19;
    }

    public double calculateFinalPrice(double subtotal, double discount, double tax) {
        return subtotal - discount + tax;
    }
}
