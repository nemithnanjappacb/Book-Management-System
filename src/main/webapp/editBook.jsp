<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<div align="center">

<h2><%="WELCOME TO EDIT PAGE" %></h2>
<form action="editbook">
<input type="number" name="id" hidden="" value="<%=request.getParameter("id") %>"><br>

<h3><%="check and edit the details" %></h3>

<input type="text" name="title" value="<%=request.getParameter("title") %>"><br>
<input type="text" name="author" value="<%=request.getParameter("author") %>"><br>
<input type="password" name="price" value="<%=request.getParameter("price") %>"><br><br>

<button>UPDATE</button>
</form>
</div>
</body>
</html>