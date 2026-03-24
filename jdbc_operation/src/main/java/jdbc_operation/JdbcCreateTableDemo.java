package jdbc_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JdbcCreateTableDemo {

	public static void main(String[] args) {
		String dbURL="jdbc:mysql://localhost:3306/testdb";
		String userName="root";
		String password="Mylu@2005";
		
		try (Connection con=DriverManager.getConnection(dbURL,userName,password)){
			String sql = "create table student" + "(Id int not null," + "Name varchar(20)," + "Course varchar(100),"
					+ "Email varchar(100)," + "primary key (Id))";
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.executeUpdate();
			System.out.println("Table created successfuly using PreapredStatement");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
}
}
