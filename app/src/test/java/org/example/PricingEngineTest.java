package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PricingEngineTest {

    @Test
    void testCalculations() {
        PricingEngine engine = new PricingEngine();

        double subtotal = engine.calculateSubtotal(1000, 2, 2000, 1);
        double discount = engine.calculateDiscount(subtotal);
        double tax = engine.calculateTax(subtotal, discount);
        double finalPrice = engine.calculateFinalPrice(subtotal, discount, tax);

        assertEquals(4000.0, subtotal);
        assertEquals(400.0, discount);
        assertEquals(684.0, tax);
        assertEquals(4284.0, finalPrice);
    }
}
