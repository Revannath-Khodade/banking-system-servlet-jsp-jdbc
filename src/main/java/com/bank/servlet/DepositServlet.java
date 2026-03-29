package com.bank.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.bank.db.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		response.setContentType("text/html");

		double amount = Double.parseDouble(request.getParameter("amount"));

		HttpSession session = request.getSession();
		String user = (String) session.getAttribute("user");
		
		if(user == null) {
			response.sendRedirect("index.jsp");
			return;
		}
		
		if(amount <= 0) {
			response.getWriter().println("Invalid Amount ❌❌");
			return;
		}

		try {
			Connection con = DBConnection.getConnection();

			String query = "UPDATE users SET balance = balance + ? WHERE username = ?";
			PreparedStatement ps = con.prepareStatement(query);

			ps.setDouble(1, amount);
			ps.setString(2, user);

			ps.executeUpdate();

			response.getWriter().println("Deposit Successful 💰");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
