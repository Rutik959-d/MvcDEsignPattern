package in.sp.dbconn;

import java.sql.DriverManager;
import java.sql.Connection;
public class DBConnection {

	
	public static Connection getConnection()
	
	{
		
		Connection con =null;
		
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mvc_db","root","Rutik@959");
			
		}
		
		catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}
