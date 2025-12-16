package com.example.EX1;

import com.example.EX1.application.CurrencyConverter;
import com.example.EX1.application.ExchangeRate;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;


class CurrencyConverterTest {

    private CurrencyConverter converter;

    @BeforeEach
    void setup() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        converter = new CurrencyConverter(rate);
    }

    @Test
    void testZeroAmount() {
        assertEquals(0, converter.madToEur(0));
        assertEquals(0, converter.eurToMad(0));
    }

    @Test
    void testNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> converter.madToEur(-10));
    }

    @Test
    void testMadToEurConversion() {
        double result = converter.madToEur(100);
        assertEquals(9, result, 0.001);
    }

    @Test
    void testEurToMadConversion() {
        double result = converter.eurToMad(10);
        assertEquals(111.1, result, 0.001);
    }

    @Test
     void testRandomValues() {
        double amount = 250;
        double expected = amount * 0.09;
        assertEquals(expected, converter.madToEur(amount), 0.001);
    }
}

