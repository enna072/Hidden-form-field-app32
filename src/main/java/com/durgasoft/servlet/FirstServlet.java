package com.durgasoft.servlet;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;

@WebServlet("/first")
public class FirstServlet extends HttpServlet implements Servlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		// first get the data from the request object
		String cid=request.getParameter("cid");
		String cname=request.getParameter("cname");
		
		//prepare dynamic form
		out.println("""
				<html>
				<body>
				<h2 style='color:red' align='center'> Durga software solution</h2>
	           <h3 style='color:blue' align='center'>Customer Registration form</h3>
	           <form action='./second' method='post'>
				<table align='center'>
				""");
		//add the visible fields
		out.println("<tr><th>Customer Address:</th><td><input type='text' name='caddr'></td></tr>");
		out.println("<tr><th>Customer Type:</th><td><input type='text' name='ctype'></td></tr>");
		out.println("<tr><td><input type='submit' value='Next'></td></tr>");
		//now add the hidden field
		out.println("<input type='hidden' name='cid' value='"+cid+"'/>");
		out.println("<input type='hidden' name='cname' value='"+cname+"'/>");
		out.println("</table></form></body></html>");
		
		
	}

}
