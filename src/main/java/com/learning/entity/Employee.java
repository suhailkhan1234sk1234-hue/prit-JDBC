package com.learning.entity;

public class Employee {
	
	private int id;
	private String name,gander;
	private int  salery;
	
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int id, String name, String gander, int salery) {
		super();
		this.id = id;
		this.name = name;
		this.gander = gander;
		this.salery = salery;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGander() {
		return gander;
	}

	public void setGander(String gander) {
		this.gander = gander;
	}

	public int getSalery() {
		return salery;
	}

	public void setSalery(int salery) {
		this.salery = salery;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", gander=" + gander + ", salery=" + salery + "]";
	}
	
	
	

}
