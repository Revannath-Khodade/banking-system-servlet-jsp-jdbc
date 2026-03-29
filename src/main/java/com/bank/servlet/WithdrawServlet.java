package com.bank.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bank.db.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/withdraw")
public class WithdrawServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		response.setContentType("text/html");

		double amount = Double.parseDouble(request.getParameter("amount"));

		HttpSession session = request.getSession();
		String user = (String) session.getAttribute("user");
		
		if(user == null) {
			response.sendRedirect("index.jsp");
			return;
		}

		if (amount <= 0) {
			response.getWriter().println("Invalid Amount ❌❌");
			return;
		}

		try {
			Connection con = DBConnection.getConnection();

			String checkQuery = "SELECT balance FROM users WHERE username = ?";
			PreparedStatement ps1 = con.prepareStatement(checkQuery);
			ps1.setString(1, user);

			ResultSet rs = ps1.executeQuery();

			if (rs.next()) {
				double balance = rs.getDouble("balance");

				if (balance >= amount) {
					String updateQuery = "UPDATE users SET balance = balance - ? WHERE username = ?";
					PreparedStatement ps2 = con.prepareStatement(updateQuery);

					ps2.setDouble(1, amount);
					ps2.setString(2, user);

					ps2.executeUpdate();

					response.getWriter().println("Withdraw Successful 💸💸");
				} else {
					response.getWriter().println("Insufficient Balance ❌❌");
				}
			} else {
				response.getWriter().println("User not found ❌❌");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
