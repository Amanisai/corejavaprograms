package com.javaprograms;

public class Parameter {
	
	static void show(int a) { //int a parameters
		
		System.out.println("Static method Called");//static method
		System.out.println(a);
	}
	
	void show(String a) { //string a parameter
		
		System.out.println("Instance method");//instance method
		System.out.println(a);
	}

	public static void main(String[] args) {
		
		System.out.println("Main method Started..");
		
		show(100);
		Parameter p = new Parameter();
		p.show("Java");
		
		System.out.println("Main method Ended..");
		

	}

}
