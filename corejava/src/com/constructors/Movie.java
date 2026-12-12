package com.constructors;

public class Movie {

	String director;
	String hero;
	String heroine;
	double budget;
	String name;

	Movie() {

	}

	public Movie(String director, String hero, String heroine, double budget, String name) {
		super();
		this.director = director;
		this.hero = hero;
		this.heroine = heroine;
		this.budget = budget;
		this.name = name;
	}

	Movie(Movie m) {
		this.director = m.director;
		this.hero = m.hero;
		this.heroine = m.heroine;
		this.budget = m.budget;
		this.name = m.name;
	}

	public static void main(String[] args) {

		Movie m = new Movie();
		m.movieInfo();

		Movie m1 = new Movie("Rajamouli", "Mahesh babu", "Priyanka Chopra", 500000000.00, "Varanasi");
		m1.movieInfo();

		Movie m2 = new Movie(m1);
		m2.movieInfo();

	}

	void movieInfo() {
		System.out.println("Director of the Movie : " + director);
		System.out.println("Hero of the Movie : " + hero);
		System.out.println("Heroine of the Movie : " + heroine);
		System.out.println("Budget of the Movie : " + budget);
		System.out.println("Name of the Movie : " + name);
		System.out.println("***********************************");
	}

}