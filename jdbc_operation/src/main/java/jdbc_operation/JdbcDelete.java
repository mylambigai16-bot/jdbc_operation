package jdbc_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JdbcDelete {

	public static void main(String[] args) {
		String dbURL="jdbc:mysql://localhost:3306/testdb";
		String userName="root";
		String password="Mylu@2005";
		
		try (Connection con=DriverManager.getConnection(dbURL,userName,password)){
			String sql5="delete from student where Name = ?";
			PreparedStatement ps5=con.prepareStatement(sql5);
			
			ps5.setString(1, "Myl");
			
			int rowsInserted = ps5.executeUpdate();
			
			if(rowsInserted >0)
				System.out.println("Data is deleted successfully");
			else
				System.out.println("Nothing is deleted");
			
		}
			catch(SQLException e) {
				e.printStackTrace();
			}
		}

	}