package com.durgasoft.servlet;

import jakarta.servlet.http.HttpServlet;
import java.io.*;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/display")
public class DisplayServlet extends HttpServlet implements Servlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		// first get the data from the request object
		String caddr=request.getParameter("caddr");
		String ctype=request.getParameter("ctype");
		String cid=request.getParameter("cid");
		String cname=request.getParameter("cname");
		String cemail=request.getParameter("cemail");
		String cmobile=request.getParameter("cmobile");
		
		out.println("""
				<html>
				<body>
				<h2 style='color:red' align='center'> Durga software solution</h2>
	           <h3 style='color:blue' align='center'>Customer Registration Details</h3>
				<table align='center' border='1'>
				""");
		out.println("<tr><th>Customer ID:</th><td>"+cid+"</tr>");
		out.println("<tr><th>Customer Name:</th><td>"+cname+"</tr>");
		out.println("<tr><th>Customer Addresss:</th><td>"+caddr+"</tr>");
		out.println("<tr><th>Customer Type:</th><td>"+ctype+"</tr>");
		out.println("<tr><th>Customer Email:</th><td>"+cemail+"</tr>");
		out.println("<tr><th>Customer Mobile:</th><td>"+cmobile+"</tr>");

		out.println("</table></body></html>");
		
		
	}

}
