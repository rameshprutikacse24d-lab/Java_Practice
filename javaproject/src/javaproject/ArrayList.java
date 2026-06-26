package javaproject;

import java.util.LinkedList;

public class ArrayList {
	public static void main(String[] args) {
		
		LinkedList<String> cities = new LinkedList<>();
		
		cities.add("Mumbai");
		cities.add("Pune");
		cities.add("Goa");
		cities.add("Nagpur");
		
		System.out.println("Cities are: ");
		for (String city : cities){
			 System.out.println(city);
			
		}
		
		System.out.println("Total number of cities : " + cities.size());
		}
	

}
