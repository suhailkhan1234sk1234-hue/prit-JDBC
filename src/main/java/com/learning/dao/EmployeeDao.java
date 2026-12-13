package com.learning.dao;
import java.sql.SQLException;
import java.util.List;
import com.learning.entity.Employee;
public interface EmployeeDao {
	
	
	
	
	public void saveEmployee(Employee employee);
	
	public void updateEmployee(Employee employee )throws SQLException;
	
	public void deleteEmployee(int id)throws SQLException;;
	
	public  Employee getEmployeeById(int id)throws SQLException;
	public  void  printEmployeeByName(String name)throws SQLException;
	
	public void printlAllEmployee()throws SQLException;
	
	public List<Employee> getAllEmloyee()throws SQLException;
	

}
