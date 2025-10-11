package com.upskill.java_3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;

public class Array_Hashmap_Hashset_HashTable {

	public static void main(String[] args) {
		
		//Array store multiple data using index
		
		int age = 30;											//Variable
		int[] ageStorm = new int[]{25, 30, 18, 28, 32, 32};			//Array
		
		//Array index			   [0] [1] [2] [3] [4]
		
		System.out.println("Student Age : " + ageStorm[5]);
		System.out.println("Total Student : " + ageStorm.length);
		
		
		String[] nameStorm = new String[]{"Anzia", "Shahin", "Sharifuzzaman", "Opy", "Sabiha"};
		
		System.out.println("Student name : " + nameStorm[2]);
		System.out.println("Total Student : " + nameStorm.length);
		
		//Multi-Dimentional Array
		int [][] ageStorm2D = {{25, 30, 18, 28, 32},		//[0][0] [0][1] [0][2] [0][3] [0][4]
							   {24, 31, 19, 24}};			//[1][0] [1][1] [1][2] [1][3] 
		
		System.out.println("Student Age 2D : " + ageStorm2D[0][1]);
		
		// Hashmap store multipul data using key-value pair, Implementation of Map interface
		
		HashMap<String, Integer> Student = new HashMap<String, Integer>();
		
		Student.put("Anzia", 25);
		Student.put("Shahin", 30);
		Student.put("Sharifuzzaman", 28);
		Student.put("Opy", 26);	
	
		System.out.println("HashMap Student Age : " + Student.get("Opy"));
		
		HashMap<String, String> Capital = new HashMap<String, String>();
		
		Capital.put("BD", "Dhaka");
		Capital.put("USA", "Washington DC");
		
		System.out.println("Capital City : " + Capital.get("BD"));
		
		//HashTable store multiple data using key-value pair, No duplicate, also is synchronized (only one thread can be modified)
		
		Hashtable<String, String> Region = new Hashtable<String, String>();
		
		Region.put("BD", "Asia");
		Region.put("USA", "America");
		
		System.out.println("Region : " + Region.get("BD"));
		
		//Hashset store unordered collection containing unique value, Implementation of Set interface
		
		HashSet<String> car = new HashSet<String>();
		
		car.add("BMW");
		car.add("Toyota");
		car.add("Audi");
		car.add("Ford");
		car.add("BMW");
		
		System.out.println("Car : " + car);
	}
}