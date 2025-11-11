package org.example;


import com.google.gson.Gson;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CurrencyConverter converter = new CurrencyConverter();

        System.out.println("=== CONVERSOR DE MONEDAS ===");
        System.out.print("Ingrese la moneda base (por ejemplo USD, MXN, EUR): ");
        String base = sc.next().toUpperCase();

        System.out.print("Ingrese la moneda destino: ");
        String target = sc.next().toUpperCase();

        System.out.print("Ingrese la cantidad a convertir: ");
        double amount = sc.nextDouble();

        try {
            double converted = converter.convert(base, target, amount);
            System.out.printf("%.2f %s = %.2f %s%n", amount, base, converted, target);
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }

        sc.close();
    }
}