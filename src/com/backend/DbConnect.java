package com.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnect {
	protected Connection con;
	public DbConnect() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			this.con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase","root","accord");
		}
		catch(ClassNotFoundException | SQLException e) {
			System.out.println("Error : "+e);
		}
	}

}
