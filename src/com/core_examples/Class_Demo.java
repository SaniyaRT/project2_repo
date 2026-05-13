package com.core_examples;

public class Class_Demo {
	int age;
	String name;
	public Class_Demo()
	{
		System.out.println("Default");
	}
	
	public Class_Demo(int age, String name)
	{
		this.age=age;
		this.name=name;
	}
	public void show()
	{
		System.out.println("Age "+age+"Name "+name);
	}
	public static void main(String[] args) {
		Class_Demo obj1=new Class_Demo();
		Class_Demo obj2=new Class_Demo( 20, "ravi");
		obj2.show();
		

	}

}
 