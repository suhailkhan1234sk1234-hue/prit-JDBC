package com.learning.dao;
import java.sql.SQLException;
import java.util.List;
import com.learning.entity.Employee;
public interface EmployeeDao {
	
	
	
	
	public void saveEmployee(Employee employee);
	
	public void updateEmployee(Employee employee )throws SQLException;
	
	public void deleteEmployee(int id);
	
	public  Employee getEmployeeById(int id);
	
	public void printlAllEmployee();
	
	public List<Employee> getAllEmloyee();
	

}
