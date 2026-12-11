package com.constructors;

public class Product {
	String productName;
	double price;
	int quantity;

	Product() {
		this("Mobile");
	}

	Product(String productName) {
		this(productName, 300000.00);
	}

	Product(String productName, double price) {
		this(productName, price, 10);
	}

	Product(String productName, double price, int quantity) {
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}

	public static void main(String[] args) {

		System.out.println("Main Method Started");
		System.out.println("********************");
		System.out.println("Available Product Information :");
		System.out.println("*******************************");

		Product p1 = new Product();
        Product p2 = new Product("Laptop");
        Product p3 = new Product("Keyboard", 1500.00);
        Product p4 = new Product("Mouse", 800.00, 5);


		p1.displayProductInfo();
		System.out.println("------------------------");
		p2.displayProductInfo();
		System.out.println("------------------------");
		p3.displayProductInfo();
		System.out.println("------------------------");

		p4.displayProductInfo();
		System.out.println("************************");
		System.out.println("Main Method Ended");

	}

	void displayProductInfo() {
		System.out.println("Product Name : " + productName);
		System.out.println("Product Price : " + price);
		System.out.println("Product Quantity : " + quantity);

	}

}
