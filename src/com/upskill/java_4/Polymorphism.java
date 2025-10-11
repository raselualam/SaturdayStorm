package com.upskill.java_4;

import com.upskill.java_1.MethodType;

public class Polymorphism extends MethodType{
	
/* Polymorphism is the ability of an object to take on many forms.
	- Method Overloading (Compile time Polymorphism/Static binding) Same method name with different signature to overload
	- Method Overridding (Runtime Polymorphism/Dynamic binding) Same method name from Parent class to override
*/

	public static void main(String[] args) {
		car(5);
		
		Polymorphism obj = new Polymorphism();
		obj.annualIncomeVoid();
	}
	
	//Method Overriding - Runtime Polymorphism - Dynamic binding
	//Same method name from Parent class to overrides
		public void annualIncomeVoid(){
			int calculateAnnualIncome = hourlyIncome * 2000;
			int rentalIncome = 25000;
			int sideHussel = 25000;
			int bonus = 25000;
			int calculateNewAnnuaLIncome = calculateAnnualIncome + rentalIncome + sideHussel + bonus;
			System.out.println("My Annual Income = " + calculateNewAnnuaLIncome);
		}
	
	//Method Overloading - Compile time Polymorphism - Static binding
	//Same method name with different signature
	
	public static void car(){
		System.out.println("My car is Tesla !");
	}
	
	public static void car(int seat){
		System.out.println("My car is Tesla ! It has seat "+ seat);
	}
	
	public static void car(String color){
		System.out.println("My car is Tesla ! It has color "+ color);
	}
	
	public static void car(int wheel, String motor){
		System.out.println("My car is Tesla ! It has wheel "+ wheel + ", It has motor " + motor);
	}
}
