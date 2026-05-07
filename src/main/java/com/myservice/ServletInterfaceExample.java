package com.myservice;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class ServletInterfaceExample implements Servlet{

	ServletConfig config;
	@Override
	public void destroy() {
		System.out.println("Serlvet is Destroyed");
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return config;
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return "My Servlet Version 1.0";
	}

	@Override
	public void init(ServletConfig config) throws ServletException {
		this.config=config;
		System.out.println("Servlet is Intialized");
		System.out.println("Servlet Config->"+getServletConfig());
		System.out.println("Servlet Info->"+getServletInfo());
		destroy();
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		pw.println("<html><body>");
		pw.println("<h1>Service Method through Servlet Interface</h1>");
		pw.println("</body></html>");
		
	}

}




