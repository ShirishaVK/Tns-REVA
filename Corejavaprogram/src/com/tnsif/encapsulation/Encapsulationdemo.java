package com.tnsif.encapsulation;
// demo for encapsulation

public class Encapsulationdemo {
	int serialnumber;  // data member
	String name;
	int age;
	
	void show() {    // member
		System.out.println(serialnumber +" "+name+" "+age);
	}
	public static void main(String[] args) {
		Encapsulationdemo e=new Encapsulationdemo();
		e.serialnumber=5;
		e.name="Shiri";
		e.age=21;
		
		e.show();
	}
	

}