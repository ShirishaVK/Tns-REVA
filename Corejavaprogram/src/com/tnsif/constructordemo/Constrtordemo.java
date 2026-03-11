package com.tnsif.constructordemo;

import java.util.Scanner;

public class Constrtordemo {
	
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the name");
	String name=sc.next();
	System.out.println("enter the id");
	int id=sc.nextInt();
	System.out.println("enter the address");
	String add=sc.next();
	
	Customer c=new Customer("shiri",10,"yelahanka");
	c.setCustomername(name);
	c.setCustomerid(id);
	c.setCustomeraddress(add);
	System.out.println(c);
}
}