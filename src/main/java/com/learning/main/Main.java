package com.learning.main;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.learning.dao.EmployeeDao;
import com.learning.dao.EmployeeDaoImpl;
import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {
		
//			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","root");
//			Statement smt = connection.createStatement();
//			smt.executeUpdate("insert into employee(id, name, gander, selary) values(10,'monu','male',5000)");
//			System.out.println("Contes..............?");
			
			
//			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","root");
//			connection.createStatement().executeUpdate("insert into employee(id, name, gander, selary) values(11,'sonu','male',5000)");
//			System.out.println("Contes..............?");
		
		
			// DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","root").createStatement().executeUpdate("insert into employee(id, name, gander, selary) values(12,'virat','male',5000)");
		
				Employee e = new Employee(14,"nizamudden","male",55000);
				EmployeeDao edao = new EmployeeDaoImpl();
				edao.saveEmployee(e);
				//edao.updateEmployee(e);
				//edao.deleteEmployee(13);
				//edao.printlAllEmployee();
				//System.err.println(edao.getEmployeeById(10));
				
				//SQL INJECTION
				//edao.printEmployeeByName("jchfg ' or '1=1");
				
				System.out.println(edao.getAllEmloyee());
				
			System.out.println("Contes..............?");
	}

}

