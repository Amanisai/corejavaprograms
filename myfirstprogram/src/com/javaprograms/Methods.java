package com.javaprograms;

public class Methods {

	public static void method1() {

		System.out.println("Method1 called...!");
		method2();
		
	}

	public static void method2() {

		System.out.println("Method2 called...!");
		method3();
		
	}

	public static void method3() {

		System.out.println("Method3 called...!");
		Methods obj = new Methods();
		obj.method4();
		
	}

	void method4() {

		System.out.println("Instance method4 called...");
		method5();
	}

	void method5() {

		System.out.println("Instance method5 called...");
		method6();
		
	}

	void method6() {

		System.out.println("Instance method6 called...");
		
	}
     
	
	public static void main(String[] args) {
		
		
		System.out.println("Main method Started..");
		method1();
		System.out.println("Main method Ended..");
		

	}

}
