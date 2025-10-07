package com.projects.spring.design_patterns;

import java.util.ArrayList;
import java.util.List;

public class SingletonClass
{
	static SingletonClass sc;
	//Dis-allow by other class not to create its instance.
	//SingletonClass sc = new SingletonClass(); ----> eager Singleton
	
	List<Employee> employees;
	private static Integer count;
	private SingletonClass()
	{
		count = 1;
		employees = new ArrayList<>();
		employees.add(new Employee(getCount(),"Suman", 22, 25000.00));
		employees.add(new Employee(getCount(),"Adam", 21, 75000.00));
		employees.add(new Employee(getCount(),"Zack", 23, 30000.00));
		employees.add(new Employee(getCount(),"Suman", 25, 80000.00));
		employees.add(new Employee(getCount(),"Suman", 32, 45000.00));
		employees.add(new Employee(getCount(),"Suman", 22, 27000.00));
		employees.add(new Employee(getCount(),"Suman", 22, 21000.00));
		
	}
	
	

	public static SingletonClass getInstance()
	{
		if(sc == null)
			sc = new SingletonClass();
		return sc;
		
	}
	
	public Integer getCount()
	{
		
		return count++;
	}



	public List<Employee> getEmployees()
	{
		
		return employees ;
	}
	
	 






	
}
