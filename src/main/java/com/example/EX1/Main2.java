
package com.example.EX1.application;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        CurrencyConverter converter = new CurrencyConverter(rate);

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        System.out.println("1: MAD to EUR");
        System.out.println("2: EUR to MAD");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.println(converter.madToEur(amount));
        } else if (choice == 2) {
            System.out.println(converter.eurToMad(amount));
        }
    }
}
