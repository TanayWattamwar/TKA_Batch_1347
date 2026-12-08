package com.tka.constructor_2;

import java.util.Scanner;

public class OperatingSystemCount_1 {
    private String name;
    private String version;
    private static int objectCount = 0; 


    public OperatingSystemCount_1() {
        objectCount++;
        acceptOSData();
        showOSData();
    }

    public OperatingSystemCount_1(String n, String v) {
        objectCount++;
        setName(n);
        setVersion(v);
        showOSData();
    }

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public void setVersion(String v) {
        version = v;
    }

    public String getVersion() {
        return version;
    }


    public void acceptOSData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Operating System Name: ");
        setName(sc.nextLine());

        System.out.print("Enter Version: ");
        setVersion(sc.nextLine());
    }

    public void showOSData() {
        System.out.println("\n--- Operating System Details ---");
        System.out.println("Name         : " + getName());
        System.out.println("Version      : " + getVersion());
    }

    public static void showObjectCount() {
        System.out.println("\nTotal OperatingSystem objects created: " + objectCount);
    }
}