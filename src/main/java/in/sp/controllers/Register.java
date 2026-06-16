package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.sp.dbconn.DBConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/regform")
public class Register extends HttpServlet

{
	@Override
	protected void doPost(HttpServletRequest req , HttpServletResponse res ) throws ServletException, IOException
	
	{
		PrintWriter out = res.getWriter();
		res.setContentType("text/html");
		
		
		String myname=req.getParameter("name1");
		String myemail=req.getParameter("email1");
		String mypass=req.getParameter("pass1");
		String mycity=req.getParameter("city1");
		

		
		
		try
		{
			Connection con = DBConnection.getConnection();
			
/*			String insert_sql_query = "INSERT INTO register VALUES(?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(insert_sql_query);
			ps.setString(1, myname);
			ps.setString(2, myemail);
			ps.setString(3, mypass);
			ps.setString(4,mycity );
			
			int count = ps.executeUpdate();
*/		
			/*------------------------------------------------------------------------------------*/		
			
			String select_sql_query = "SELECT *FROM register WHERE email =?";
			PreparedStatement ps1= con.prepareStatement(select_sql_query);
			ps1.setString(1, myemail);
			
			ResultSet rs = ps1.executeQuery();
			
			if(rs.next())
			{
				out.println("<h3 style='color:red'>EmailId "  + myemail+" Is Registered Already!</h3>");
				RequestDispatcher rd = req.getRequestDispatcher("/login.html");
				rd.include(req,res);
			}
			else {
				String insert_sql_query = "INSERT INTO register VALUES(?,?,?,?)";
				PreparedStatement ps = con.prepareStatement(insert_sql_query);
				ps.setString(1, myname);
				ps.setString(2, myemail);
				ps.setString(3, mypass);
				ps.setString(4,mycity );
				
				int count = ps.executeUpdate();
				
				/*------------------------------------------------------------------------------------*/
				if(count>0)
				{
					out.println("<h3 style='color:green'> REGISTERED SUCCESFULLY</h3>");
					RequestDispatcher rd = req.getRequestDispatcher("/login.html");
					rd.include(req,res);
				}
				else
				{
					out.println("<h3 style='color:red'> REGISTERED UNSUCCESFULLY</h3>");
					RequestDispatcher rd = req.getRequestDispatcher("/register.html");
					rd.include(req,res);
				}
			}
			
			
		}
		catch(Exception e)
		
		{
			e.printStackTrace();
			
		}
		
		}
	}


