package com.learning.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.learning.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao {
	private static Connection connection;
	
	public static final String  INSERT_QUERY = "INSERT INTO EMPLOYEE (ID,NAME,GANDER,SALERY) VALUES(?,?,?,?)";
	public static final String  UPDATE_QUERY = "UPDATE EMPLOYEE SET NAME = '%s', SALERY =%d  WHERE ID = %d ";
	public static final String  DELETE_QUERY = "DELETE FROM EMPLOYEE WHERE ID = %d ";
	
	static {
	try {
		 connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","root");
	} catch (SQLException e) {
		e.printStackTrace();
		
	}
	
}
	@Override
	public void saveEmployee(Employee employee) {
		
		try(PreparedStatement ps = connection.prepareStatement(INSERT_QUERY)) {
			
			//statemenet.executeUpdate("insert into employee(id, name, gander, selary) values(12,'virat','male',5000)");
			//statemenet.executeUpdate("insert into employee(id, name, gander, selary) values(" + employee.getId() + ", '" + employee.getName() + "', '" + employee.getGander() + "', " + employee.getSalery() + ")");
			
			//System.err.println("\"insert into employee(id, name, gander, selary) values(\" + employee.getId() + \", '\" + employee.getName() + \"', '\" + employee.getGander() + \"', \" + employee.getSalery() + \")\"");
			ps.setInt(1, employee.getId());
			ps.setString(2, employee.getName());
			ps.setString(3, employee.getGander());
			ps.setInt(4, employee.getSalery());
			
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateEmployee(Employee employee) throws SQLException {
		Statement statemenet = connection.createStatement();
		
		statemenet.executeUpdate(String.format(UPDATE_QUERY,employee.getName(),employee.getSalery(), employee.getId()));
		
		System.out.println(String.format(UPDATE_QUERY,employee.getName(),employee.getSalery(), employee.getId()));
	
		
		
	}

	@Override
	public void deleteEmployee(int id) {
		
			try(Statement statemenet = connection.createStatement()) {
			statemenet.executeUpdate(String.format(DELETE_QUERY, id));
			System.out.println(String.format(DELETE_QUERY, id));
			
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
		}

	

	@Override
	public void printlAllEmployee()throws SQLException {
		
	Statement statemenet = connection.createStatement();
	 ResultSet resultset = statemenet.executeQuery("SELECT * FROM DUCAT.EMPLOYEE");
	 System.err.println("SELECT * FROM DUCAT.EMPLOYEE");
	 while(resultset.next()) {
		 
		 System.out.println("id = "+resultset.getInt(1)+"\tName = "+resultset.getString(2)+"\tGander = "+resultset.getString(3)+"\tSalery = "+resultset.getInt(4));
	 }
	 
	}

	@Override
	public List<Employee> getAllEmloyee() throws SQLException{
		
		Statement statemenet = connection.createStatement();
		 ResultSet resultset = statemenet.executeQuery("SELECT * FROM DUCAT.EMPLOYEE");
		 System.err.println("SELECT * FROM DUCAT.EMPLOYEE");
		 List<Employee> emps = new ArrayList();
		 
		while( resultset.next()) {
		 Employee e = new  Employee();
		 e.setId(resultset.getInt(1));
		 e.setName(resultset.getString(2));
		 e.setGander(resultset.getString(3));
		 e.setSalery(resultset.getInt(4));
		 emps.add(e);
		}
		
		return emps;
	}

	@Override
	public Employee getEmployeeById(int id) throws SQLException {
		Statement statemenet = connection.createStatement();
		 ResultSet resultset = statemenet.executeQuery("SELECT * FROM DUCAT.EMPLOYEE WHERE ID = "+id);
		 System.err.println("SELECT * FROM DUCAT.EMPLOYEE WHERE ID = "+id);
		 Employee e = new  Employee();
		 resultset.next();
		 e.setId(resultset.getInt(1));
		 e.setName(resultset.getString(2));
		 e.setGander(resultset.getString(3));
		 e.setSalery(resultset.getInt(4));
		
		return e;
	}
	
	@Override
	public void  printEmployeeByName(String name)throws SQLException {
		PreparedStatement ps = connection.prepareStatement("SELECT * FROM DUCAT.EMPLOYEE WHERE NAME = ?");
		 System.err.println("SELECT * FROM DUCAT.EMPLOYEE WHERE NAME = ?");
		 
		 ps.setString(1, name);
		 
		 ResultSet resultset = ps.executeQuery();
		 
		  while (resultset.next()) {
			  System.out.println("Id = "+resultset.getInt(1)+"\tName = "+resultset.getString(2)+"\tGander = "+resultset.getString(3)+"\tSalery = "+resultset.getInt(4));
		  }
			
	}
	
	

}
