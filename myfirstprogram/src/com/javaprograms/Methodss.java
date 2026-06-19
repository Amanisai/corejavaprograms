package com.javaprograms;

public class Methodss {



	static void method1() {

		System.out.println("method1 called !");
		method2();

	}

	static void method2() {

		System.out.println("method2 called !");
	
	}

	void method3() {

		System.out.println("method3 called !");
		method1();
	}

	void method4() {

		System.out.println("method4 called !");
	}

	public static void main(String[] args) {

		System.out.println("main method Started !");
		Methodss m = new Methodss();
		m.method3();
		System.out.println("main Method Ended !");

	}

}
