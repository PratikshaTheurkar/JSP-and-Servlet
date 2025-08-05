package com.jdbc_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBC_Connection {

	private static final String DriverName = "oracle.jdbc.driver.OracleDriver";
	private static final String url = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String UserName = "system";
	private static final String Password = "system";

	public static Connection getConnection() {
		
		Connection con = null;
		
		try {
			Class.forName(DriverName);
			
			con = DriverManager.getConnection(url, UserName, Password);
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
		
	}
}
