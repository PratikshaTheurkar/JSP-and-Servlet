package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.Employee;
import com.jdbc_connection.CrudOperation;


@WebServlet("/saveServlet")
public class saveServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		//getting jsp page data on server page
		String roll_no = request.getParameter("roll");
		String name = request.getParameter("name");
		String Password = request.getParameter("pass");
		
		//Display jsp page data on console
		System.out.println(roll_no);
		System.out.println(name);
		System.out.println(Password);
		
		//Add These data in Employee Object using setter method
		
		Employee emp = new Employee();
		emp.setRoll_no(roll_no);
		emp.setName(name);
		emp.setPass(Password);
		
		//call method to insert data in database
		CrudOperation crudOperation = new CrudOperation();
		crudOperation.saveData(emp);
	}

}
