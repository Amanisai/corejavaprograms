package com.javaprograms;

class Employee {
	
	int employeeId;
	String employeeName;
	int Salary;
	String Dept;
	
	public static void main(String[] args) {
		
		Employee emp = new Employee();
		
		emp.employeeId = 12;
		emp.employeeName = "Amani";
		emp.Salary = 200000;
		emp.Dept = "FullStack";
		
		System.out.println(emp.employeeId);
		System.out.println(emp.employeeName);
		System.out.println(emp.Salary);
		System.out.println(emp.Dept);
		
		
	}
}
