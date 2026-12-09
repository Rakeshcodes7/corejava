package com.corejava;

// parameterized Constructor
public class Employee {

	String empName;
	int empId;
	double sal;
	String compName;

	Employee(int empId, String empName, double sal, String compName) {
//		empId = a;
//		empName = b;
//		sal = c;
		this.empId = empId;
		this.empName = empName;
		this.sal = sal;
		this.compName= compName;
	}

	public static void main(String[] args) {
		Employee obj = new Employee(101, "Rakesh", 50000.00, "Apple");
		Employee obj1 = new Employee(102, "Ram", 45000.00, "Google");
		Employee obj2 = new Employee(103, "Vardhan", 60000.00, "Microsoft");
		
		obj.empInfo();
		obj1.empInfo();
		obj2.empInfo();
	}	
//		System.out.println(obj.empId + " " + obj.empName + " " + obj.sal+" "+ obj.compName);
//		System.out.println(obj1.empId + " " + obj1.empName + " " + obj1.sal+" "+ obj1.compName);
//		System.out.println(obj2.empId + " " + obj2.empName + " " + obj2.sal+" "+ obj2.compName);
	void empInfo() {
		
	System.out.println("Employee Id: "+ empId);
	System.out.println("Employee Name :" + empName);
	System.out.println("Employee Salary :"+ sal);
	System.out.println("Employee Company :" + compName);
	System.out.println("**************************");
	}
}
