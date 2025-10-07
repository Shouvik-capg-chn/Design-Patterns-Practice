package com.projects.spring.design_patterns;

public class Employee
{
	private Integer employee_id;
	private String employee_name;
	private Integer employee_age;
	private Double employee_salary;
	
	
	public Employee(Integer employee_id, String employee_name, Integer employee_age, Double employee_salary)
	{
		super();
		this.employee_id = employee_id;
		this.employee_name = employee_name;
		this.employee_age = employee_age;
		this.employee_salary = employee_salary;
	}
	public Integer getEmployee_id()
	{
		return employee_id;
	}
	public void setEmployee_id(Integer employee_id)
	{
		this.employee_id = employee_id;
	}
	public String getEmployee_name()
	{
		return employee_name;
	}
	public void setEmployee_name(String employee_name)
	{
		this.employee_name = employee_name;
	}
	public Integer getEmployee_age()
	{
		return employee_age;
	}
	public void setEmployee_age(Integer employee_age)
	{
		this.employee_age = employee_age;
	}
	public Double getEmployee_salary()
	{
		return employee_salary;
	}
	public void setEmployee_salary(Double employee_salary)
	{
		this.employee_salary = employee_salary;
	}
	
	@Override
	public String toString()
	{
		return "Employee [employee_id=" + employee_id + ", employee_name=" + employee_name + ", employee_age="
				+ employee_age + ", employee_salary=" + employee_salary + "]";
	}
}
	
	
	
	
	
	
	
	
	


