package com.constructors;

/// 3. Car – Initialize brand, model, color and price using a constructor
public class Car {
	String brand;
	String model;
	String color;
	double price;

	Car(String brand, String model, String color, double price) {
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.price = price;

	}

	public static void main(String[] args) {

		System.out.println("Main method Started");
		System.out.println("---------------------");
		Car obj1 = new Car("Toyota", "Fortuner", "Black", 5500000.00);
		Car obj2 = new Car("BMW", "X5", "White", 8500000.00);
		Car obj3 = new Car("Tata", "Nexon", "Red", 150000.00);

		obj1.displayCarInfo();
		obj2.displayCarInfo();
		obj3.displayCarInfo();
		System.out.println("Main method Ended");
	}

	void displayCarInfo() {
		System.out.println("Car Brand : " + brand);
		System.out.println("Car Model : " + model);
		System.out.println("Car color : " + color);
		System.out.println("Car Price : " + price);
		System.out.println("----------------------");
	}
}