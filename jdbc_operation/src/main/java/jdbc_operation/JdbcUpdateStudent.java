package jdbc_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JdbcUpdateStudent {

	public static void main(String[] args) {
		String dbURL="jdbc:mysql://localhost:3306/testdb";
		String userName="root";
		String password="Mylu@2005";
		
		try (Connection con=DriverManager.getConnection(dbURL,userName,password)){
			String sql4="update student set Course = ?, Email = ? where Name = ?";
			PreparedStatement ps4=con.prepareStatement(sql4);
			
			ps4.setString(1, "Tamil");
			ps4.setString(2, "myl16@gmail.com");
			ps4.setString(3, "Myl");
			
			int rowsInserted = ps4.executeUpdate();
			
			if(rowsInserted >0)
				System.out.println("A new user was inserted successfully");
			else
				System.out.println("Nothing inserted");
			
		}
			catch(SQLException e) {
				e.printStackTrace();
			}
		}

	}


