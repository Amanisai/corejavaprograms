package com.javaprograms;

public class Movie {
	
	static String Industry = "Tollywood";
	
	int movieId;
	String movieName;
	


	public static void main(String[] args) {
		Movie obj = new Movie();
		obj.movieId=1;
		obj.movieName="kgf";
		System.out.println(obj.movieId);
		System.out.println(obj.movieName);
		System.out.println(Industry);
		
		System.out.println();
		
		Movie obj1 = new Movie();
		obj1.movieId=102;
		obj1.movieName="rrr";

		System.out.println(obj1.movieId);
		System.out.println(obj1.movieName);
		System.out.println(Industry);

	}

}
