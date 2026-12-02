package com.corejava;

public class Garbage {

	    void rakesh() {
	        System.out.println("learning java program");
	    }

	    static void createObject() {
	        Garbage g4 = new Garbage();
	        System.out.println("Object created inside method");
	    }

	    public static void main(String[] args) {

	        // Creating three objects
	        Garbage g1 = new Garbage();
	        Garbage g2 = new Garbage();
	        Garbage g3 = new Garbage();

	        System.out.println(g1);
	        System.out.println(g2);
	        System.out.println(g3);

	        // 1. Nullifying a reference
	        g1 = null;

	        // 2. Reassigning a reference
	        g2 = g3;

	        System.out.println(g2);
	        System.out.println(g3);

	        // 3. Anonymous object
	        new Garbage().rakesh();

	        // 4. Object eligible after method execution
	        createObject();

	        // Requesting garbage collection
	        System.gc();
	    }
	}