package jdbc_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcSelectStudent {

	public static void main(String[] args) {
		
		String dbURL="jdbc:mysql://localhost:3306/testdb";
		String userName="root";
		String password="Mylu@2005";
		
		try (Connection con=DriverManager.getConnection(dbURL,userName,password)){
			String sql3="select * from student";
			
			PreparedStatement ps=con.prepareStatement(sql3);
			ResultSet rs=ps.executeQuery();
			int count =0;
			
			while(rs.next()) {
				int Id=rs.getInt("Id");
				String Name=rs.getString("Name");
				String Course=rs.getString("Course");
				String Email=rs.getString("Email");
				
				String output = "Student #%d - %s - %s - %s";
				System.out.println(String.format(output,++count,Id,Name,Course,Email));
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
