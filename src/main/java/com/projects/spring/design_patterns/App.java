package com.projects.spring.design_patterns;

public class App
{
	public static void main(String args[])
	{
		SingletonClass sc1 = SingletonClass.getInstance();
		
		for(Employee employee : sc1.getEmployees())
		{
			System.out.println(employee);
		}
	}

}
