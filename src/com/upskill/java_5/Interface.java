package com.upskill.java_5;

public interface Interface {
	
	public abstract void icar();
	
	public abstract void icolor();
	
	public abstract int iseat();
	
	public abstract int iWheel();
	
	public abstract void iDoor();
	
	
/*
 
	(Parent)				   (Keyword) 				(Child)					 (Keyword) 					(GrandChild)
							
	Class						extends					 Class		 
	Abstract Class				extends					 Class
	Interface 			  		implements				 Class
	Interface (2)			 	extends					Interface (3+2)  			implements					Class (-5)
	Interface 		  			implements				Abstract Class
	Abstract Class (2)		 	extends					Interface  (2+2)   			implements					Class (-4)	
	
*/
	
}