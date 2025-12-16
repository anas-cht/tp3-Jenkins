package com.example.EX1.application;


public class ExchangeRate {

    private double madToEurRate;
    private double eurToMadRate;

    public ExchangeRate(double madToEurRate, double eurToMadRate) {
        setMadToEurRate(madToEurRate);
        setEurToMadRate(eurToMadRate);
    }

    public double getMadToEurRate() {
        return madToEurRate;
    }

    public double getEurToMadRate() {
        return eurToMadRate;
    }

    public void setMadToEurRate(double rate) {
        if (rate <= 0) {
            throw new IllegalArgumentException("MAD to EUR rate must be positive");
        }
        this.madToEurRate = rate;
    }

    public void setEurToMadRate(double rate) {
        if (rate <= 0) {
            throw new IllegalArgumentException("EUR to MAD rate must be positive");
        }
        this.eurToMadRate = rate;
    }
}


