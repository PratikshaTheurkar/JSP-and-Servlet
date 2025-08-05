package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.Employee;
import com.jdbc_connection.CrudOperation;

@WebServlet("/viewServlet")
public class viewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		PrintWriter out = response.getWriter();
		out.println("Employee List");//print data on server
		
		CrudOperation crudOperation = new CrudOperation();
		List<Employee> list = crudOperation.getAllEmployees();
		
		for(Employee e : list) {
			
		out.println(e.getRoll_no()+"  "+e.getName()+"  "+e.getPass());
		
		}
	}

}
