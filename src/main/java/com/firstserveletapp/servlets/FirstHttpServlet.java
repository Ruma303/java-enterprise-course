package com.firstserveletapp.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FirstHttpServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

    public FirstHttpServlet() {}
    
//	@Override
//	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
//		PrintWriter pw = res.getWriter();
//		pw.print("<h1>Hello from Http Servlet</h1>");
//		pw.print("<h1>Today is " + new Date() + "</h1>");
//	}

    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		PrintWriter pw = res.getWriter();
		pw.print("<h1>Hello from doGet HttpServlet!</h1>");
		pw.print("<h1>Today is " + new Date() + "</h1>");
	}
	
//	@Override
//	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
//		PrintWriter pw = res.getWriter();
//		pw.print("<h1>Hello from doPost HttpServlet!</h1>");
//		pw.print("<h1>Today is " + new Date() + "</h1>");
//	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	    doGet(req, res);
	}
}
