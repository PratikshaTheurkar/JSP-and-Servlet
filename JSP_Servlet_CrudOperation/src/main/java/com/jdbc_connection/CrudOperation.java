package com.jdbc_connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.entity.Employee;

public class CrudOperation {

	//insert data in database using jdbc connection
	public void saveData(Employee employee) {
		
		Connection con = JDBC_Connection.getConnection();
		try {
			PreparedStatement ps =con.prepareStatement("insert into EMPLOYEE1 values(?,?,?)");
			ps.setString(1, employee.getRoll_no());
			ps.setString(2, employee.getName());
			ps.setString(3, employee.getPass());
			ps.executeQuery();
			
			con.close();
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
//delete data from database using jdbc connection
public int deleteData(String i) {
	
		int status = 0;
		
		Connection con = JDBC_Connection.getConnection();
		try {
			PreparedStatement ps =con.prepareStatement("delete from employee1 where roll_no=?");
			ps.setString(1, i);
			ps.executeQuery();
			
			con.close();
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return status;
	}

//view all data on database
public List<Employee> getAllEmployees(){
	
	List<Employee> list = new ArrayList<Employee>();
	
	Connection con = JDBC_Connection.getConnection();
	try {
		
		PreparedStatement ps =con.prepareStatement("select * from employee1");
		
		ResultSet rs =ps.executeQuery();
		while(rs.next()) {
			
			Employee emp = new Employee();
			emp.setRoll_no(rs.getString(1));
			emp.setName(rs.getString(2));
			emp.setPass(rs.getString(3));
			
			list.add(emp);
		}
		con.close();
		ps.close();
		rs.close();
	} catch (SQLException e) {
		e.printStackTrace();
	}
	return list;
}
}
