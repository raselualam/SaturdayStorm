package com.upskill.java_1;

public class Variables {
	
//Variables in Java

	public static void main(String[] args) {
		
		Variables obj = new Variables();	//ClassName ObjectName = new ClassName();
		obj.NY("Queens");
		
		System.out.println(region);
		System.out.println(obj.country);
		
	}
	
	String country = "USA";					//Global or Instance variable - Variables declared in Class level, outside method
	
	static String region = "North America"; //Static variable - variables belong to class and don't required creating object
	
	public void NJ(){
		String city = "Paterson";			//Local variable - variables declared in methods
		System.out.println(city);
		System.out.println(country);
	}
	
	public void NY(String county){			//Method parameter - variables used as method parameter	
		String city = "Jackson Heights";
		System.out.println(city);
		System.out.println(country);
		System.out.println(county);
	}
	
	public void CT(){
		String city = "Hartfort";
		System.out.println(city);
		System.out.println(country);
	}
}