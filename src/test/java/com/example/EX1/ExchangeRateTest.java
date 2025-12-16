package com.example.EX1.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExchangeRateTest {

    @Test
    void testGetters() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        assertEquals(0.09, rate.getMadToEurRate());
        assertEquals(11.11, rate.getEurToMadRate());
    }

    @Test
    void testInvalidRates() {
        assertThrows(IllegalArgumentException.class,
                () -> new ExchangeRate(-1, 11));
    }

    @Test
    void testSetterUpdate() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        rate.setMadToEurRate(0.1);
        assertEquals(0.1, rate.getMadToEurRate());
    }

    @Test
    void testInvalidSetter() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        assertThrows(IllegalArgumentException.class,
                () -> rate.setMadToEurRate(0));
    }
}

