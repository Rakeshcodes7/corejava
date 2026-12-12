package com.constructors;

public class Hospital {
	int patientId;
	String patientName;
	int age;
	int roomNumber;

	Hospital() {
		this(0);
	}

	Hospital(int patientId) {
		this(patientId, "Not Assigned");
	}

	Hospital(int patientId, String patientName) {
		this(patientId, patientName, 23);
	}

	Hospital(int patientId, String patientName, int age) {
		this(patientId, patientName, age, 101);
	}

//	Copy Constructor..
	Hospital(Hospital h) {
		this.patientId = h.patientId;
		this.patientName = h.patientName;
		this.age = h.age;
		this.roomNumber = 301;
	}


	Hospital(int patientId, String patientName, int age, int roomNumber) {
		this.patientId = patientId;
		this.patientName = patientName;
		this.age = age;
		this.roomNumber = roomNumber;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		System.out.println("********************");
		System.out.println("Patient Information :");
		System.out.println("********************");

		Hospital h1 = new Hospital();
		Hospital h2 = new Hospital(101);
		Hospital h3 = new Hospital(102, "Rakesh");
		Hospital h4 = new Hospital(103, "Rahul", 25);
		Hospital h5 = new Hospital(104, "Kumar", 30, 205);
		Hospital h6 = new Hospital(h5);

		h1.displayPatientInfo();
		System.out.println("********************");
		h2.displayPatientInfo();
		System.out.println("********************");
		h3.displayPatientInfo();
		System.out.println("********************");
		h4.displayPatientInfo();
		System.out.println("********************");
		h5.displayPatientInfo();
		System.out.println("********************");
		h6.displayPatientInfo();

		System.out.println("********************");
		System.out.println("Main Method Ended");
	}

	void displayPatientInfo() {

		System.out.println("Patient ID : " + patientId);
		System.out.println("Patient Name : " + patientName);
		System.out.println("Patient Age : " + age);
		System.out.println("Patient Room Number : " + roomNumber);
	}

}
