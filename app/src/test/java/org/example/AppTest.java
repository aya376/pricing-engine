package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void testPricingCalculations() {
        double price1 = 1000;
        double price2 = 2000;
        int qty1 = 2;
        int qty2 = 1;

        double subtotal = price1 * qty1 + price2 * qty2;
        double discount = subtotal * 0.10;
        double tax = (subtotal - discount) * 0.19;
        double finalPrice = subtotal - discount + tax;

        // تحقق أن الحسابات صحيحة
        assertEquals(4000.0, subtotal);
        assertEquals(400.0, discount);
        assertEquals(684.0, tax);
        assertEquals(4284.0, finalPrice);
    }
}
