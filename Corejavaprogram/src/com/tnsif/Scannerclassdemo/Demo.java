package com.tnsif.Scannerclassdemo;

import java.util.Scanner;

// demo for scanner class
public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the number");
        int a = sc.nextInt();
        sc.nextLine();  // consume leftover newline

        System.out.println("enter the name");
        String b = sc.nextLine();

        System.out.println("Number: " + a);
        System.out.println("Name: " + b);
    }
}