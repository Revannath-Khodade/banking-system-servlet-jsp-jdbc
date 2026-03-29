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
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Welcome to Bank DashBord 🎉</h2>

	<a href = "deposit.jsp">Deposit Money</a><br><br>
	<a href="logout">Logout</a>
</body>
</html>