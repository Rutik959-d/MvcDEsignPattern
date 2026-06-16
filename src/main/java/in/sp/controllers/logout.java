package in.sp.controllers;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class logout {
	
protected void doGet(HttpServletRequest req , HttpServletResponse res ) throws ServletException, IOException
	
	{
	
	HttpSession session = req.getSession();
	session.invalidate();
	RequestDispatcher rd = req.getRequestDispatcher("/login.html");
	rd.include(req,res);
	}
	}


