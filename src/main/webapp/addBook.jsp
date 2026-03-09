<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> ADD BOOK PAGE</title>
</head>
<body>
<div align="center">

<h2><%="WELCOME TO ADD BOOK DETAILS" %></h2> <br> <br>
<h2><%="INSERT THE VALUE" %></h2>


<form action="savebook">

<input type="text" placeholder="Enter your title" name="title"><br>
<input type="text" placeholder="Enter the author name" name="author"><br>
<input type="number" placeholder="Enter the price" name="price"><br>

<button>SAVE</button>

</form>
</div>
</body>
</html>