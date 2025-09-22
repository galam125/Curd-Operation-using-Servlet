package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


@WebServlet("/CurdOperationUsingServlet")
public class CurdOperationUsingServlet extends HttpServlet {


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// read or get the form data	
		
		String name =request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		// set the response type
		response.setContentType("text/html");
		// response
		PrintWriter out =response.getWriter();
		
		out.println("<h1>Welcome to form name"+name+" </h1>");
		out.println("<h1>Welcome to form email"+email+" </h1>");
		out.println("<h1>Welcome to form password"+password+" </h1>");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try {
				Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/kiran","root","Kiran123@");
				PreparedStatement pst=con.prepareStatement("insert into Register1 (name,email,password) VALUES (?,?,?)");
				pst.setString(1, name);
				pst.setString(2, email);
				pst.setString(3, password);
				pst.executeUpdate();
		        out.println("<h1>Successfully inserted form data to the database</h1>");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	}

}
