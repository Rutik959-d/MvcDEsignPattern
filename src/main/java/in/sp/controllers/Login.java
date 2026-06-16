package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import in.sp.model.User;

import in.sp.dbconn.DBConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/loginform")
public class Login extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException

	{
		
		PrintWriter out = res.getWriter();
		res.setContentType("text/html");
		
		String myemail = req.getParameter("email1");
		String mypass = req.getParameter("pass1");
		
		try
		{
            Connection con = DBConnection.getConnection();
			
			String select_sql_query = "SELECT *FROM register WHERE email =? AND password =?";
			PreparedStatement ps = con.prepareStatement(select_sql_query);
			ps.setString(1, myemail);
			ps.setString(2, mypass);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				User user = new User();
				
				user.setName(rs.getString("name"));
				user.setEmail(rs.getString("email"));
				user.setCity(rs.getString("city"));
				
				
				HttpSession session= req.getSession();
				session.setAttribute("session_user", user);
				
				RequestDispatcher rd =req.getRequestDispatcher("/profile.jsp");
				rd.include(req, res);
				
				}
			
			else
			{
				out.println("<h3 style='color:red'> EMAILID AND PASSWORD DIDNT MATCHED</h3>");
				RequestDispatcher rd = req.getRequestDispatcher("/login.html");
				rd.include(req,res);
			}
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
		

	}

}
