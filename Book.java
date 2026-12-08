package com.tka.constructor_2;

import java.util.Scanner;

public class Book {
    private String title;
    private String author;
    private double price;

    public Book() {
        acceptBookData();
        showBookData();
    }

    public Book(String t, String a, double p) {
        setTitle(t);
        setAuthor(a);
        setPrice(p);
        showBookData();
    }

    public void setTitle(String t) {
        title = t;
    }

    public String getTitle() {
        return title;
    }

    public void setAuthor(String a) {
        author = a;
    }

    public String getAuthor() {
        return author;
    }

    public void setPrice(double p) {
        price = p;
    }

    public double getPrice() {
        return price;
    }

    public void acceptBookData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Book Title: ");
        setTitle(sc.nextLine());

        System.out.print("Enter Book Author: ");
        setAuthor(sc.nextLine());

        System.out.print("Enter Book Price: ");
        setPrice(sc.nextDouble());
    }

    public void showBookData() {
        System.out.println("\n--- Book Details ---");
        System.out.println("Title  : " + getTitle());
        System.out.println("Author : " + getAuthor());
        System.out.println("Price  : " + getPrice());
    }
}