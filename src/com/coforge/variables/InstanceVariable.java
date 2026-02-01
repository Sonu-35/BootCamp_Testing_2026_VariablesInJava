package com.coforge.variables;

public class InstanceVariable {
	
	public int rollNum;
	public String name;
	public int totalMarks;
	public int number;
		
	public static void main(String[] args) {
		InstanceVariable in = new InstanceVariable();
		in.rollNum = 22020;
		in.name = "Sonu";
		in.totalMarks = 495;
		in.number = 97882;

		
		System.out.println("Roll no is: " + in.rollNum);
		System.out.println("Name is: " + in.name);
		System.out.println("Total Marks: " + in.totalMarks);
		System.out.println("Number: " + in.number);
	}

}
