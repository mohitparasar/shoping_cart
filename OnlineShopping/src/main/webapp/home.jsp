<%@ page import="com.model.User" %>

<%
User user = (User)session.getAttribute("user");

if(user == null)
{
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
</head>
<body>

<h1>Welcome <%= user.getName() %></h1>

<h2>Online Shopping System</h2>

<a href="products">View Products</a>

<br><br>

<a href="cart.jsp">View Cart</a>

</body>
</html>