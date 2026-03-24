package jdbc_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class NewUserRowCreate {

	public static void main(String[] args) {
		
		String dbURL="jdbc:mysql://localhost:3306/testdb";
		String userName="root";
		String password="Mylu@2005";
		
		try (Connection con=DriverManager.getConnection(dbURL,userName,password)){
		String sql1 = "insert into student (Id,Name,Course,Email) values (?,?,?,?)";
		PreparedStatement ps1=con.prepareStatement(sql1);
		ps1.setInt(1,56);
		ps1.setString(2,"Myl");
		ps1.setString(3,"Maths");
		ps1.setString(4,"Myl@gmail.com");
		
		int rowsInserted = ps1.executeUpdate();
		
		if(rowsInserted >0)
			System.out.println("A new user was inserted successfully");
		
	}
		catch(SQLException e) {
			e.printStackTrace();
		}


	}

}
