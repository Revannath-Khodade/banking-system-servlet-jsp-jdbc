<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
	String user = (String) session.getAttribute("user");

	double balance = 0;
	try {
		java.sql.Connection con = com.bank.db.DBConnection.getConnection();
		
		String query = "SELECT balance FROM users WHERE username = ?";
		java.sql.PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, user);
		
		java.sql.ResultSet rs = ps.executeQuery();
		
		if(rs.next()) {
			balance = rs.getDouble("balance");
		}
	} catch(Exception e) {
		e.printStackTrace();
	}
%>
<h3>Your Balance: ₹ <%= balance %></h3>

<!DOCTYPE html>
<html>
<head>
</head>
<body>
	<h2>Welcome to Bank DashBord 🎉</h2>

	<a href="deposit.jsp">Deposit Money</a>
	<br>
	<br>
	<a href="withdraw.jsp">Withdraw Money</a>
	<br>
	<br>
	<a href="logout">Logout</a>
</body>
</html>