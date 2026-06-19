package com.javaprograms;

public class Garbage {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("GC Finalized...");
	}
	public static void outofscope() {
		
		Garbage obj = new Garbage();
	}
	public static void main(String[] args) {
		System.out.println("Main Method started");
		Garbage obj1 = new Garbage();
		Garbage obj2 = new Garbage();
		Garbage obj3 = new Garbage();
		
		System.out.println(obj1);
		System.out.println(obj2);
		System.out.println(obj3);
		
		obj1 = null; //nullifying
		
		obj2  = obj3; //re - assigning  
		
		outofscope(); // out of scope
		
		System.gc();
		
	

	}

}
