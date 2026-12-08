package com.tka.constructor_2;

import java.util.Scanner;

public class Car {
    private String brand;
    private String model;
    private double price;

    public Car() {
        acceptCarData();
        showCarData();
    }

    public Car(String b, String m, double p) {
        setBrand(b);
        setModel(m);
        setPrice(p);
        showCarData();
    }

    public void setBrand(String b) {
        brand = b;
    }

    public String getBrand() {
        return brand;
    }

    public void setModel(String m) {
        model = m;
    }

    public String getModel() {
        return model;
    }

    public void setPrice(double p) {
        price = p;
    }

    public double getPrice() {
        return price;
    }

    public void acceptCarData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Car Brand: ");
        setBrand(sc.nextLine());

        System.out.print("Enter Car Model: ");
        setModel(sc.nextLine());

        System.out.print("Enter Car Price: ");
        setPrice(sc.nextDouble());
    }

    public void showCarData() {
        System.out.println("\n--- Car Details ---");
        System.out.println("Brand : " + getBrand());
        System.out.println("Model : " + getModel());
        System.out.println("Price : " + getPrice());
    }
}