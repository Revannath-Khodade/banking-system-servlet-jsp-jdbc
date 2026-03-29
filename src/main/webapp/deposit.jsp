<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
	String user = (String) session.getAttribute("user");
	if (user == null) {
		response.sendRedirect("index.jsp");
		return;
	}
%>

<!DOCTYPE html>
<html>
<head>
</head>
<body>

	<h2>Deposit Money 💰</h2>

	<form action="deposit" method="post">
		Enter Amount: <input type="number" name="amount"><br><br>
		<input type = "submit" value = "Deposit">
	</form>
	
	<a href="dashboard.jsp">Back</a>

</body>
</html>
