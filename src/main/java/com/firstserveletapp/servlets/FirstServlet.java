package com.firstserveletapp.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class FirstServlet implements Servlet {
	
	ServletConfig config = null;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		this.config = config;
		System.out.println("Servlet is initialized.");
	}


	@Override
	public ServletConfig getServletConfig() {
		return null;
	}
	

	@Override
	public String getServletInfo() {
		return null;
	}
	
	
	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		PrintWriter pw = arg1.getWriter();
		pw.println("<h1>This is my first servlet program</h1>");
		pw.print("<h1>Today is " + new Date() + "</h1>");
	}
	
	
	@Override
	public void destroy() {}

}
