package com.example.EX1.application;

public class CurrencyConverter {

    private ExchangeRate exchangeRate;

    public CurrencyConverter(ExchangeRate exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public double madToEur(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        return amount * exchangeRate.getMadToEurRate();
    }

    public double eurToMad(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        return amount * exchangeRate.getEurToMadRate();
    }
}
