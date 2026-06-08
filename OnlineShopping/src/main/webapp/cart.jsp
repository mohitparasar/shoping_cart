<%@ page import="java.util.ArrayList"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping Cart</title>
</head>
<body>

<h2>Your Cart</h2>

<%
ArrayList<String> cart =
(ArrayList<String>)session.getAttribute("cart");

if(cart == null || cart.size() == 0)
{
%>

<h3>Cart is Empty</h3>

<%
}
else
{
%>

<ul>

<%
for(String item : cart)
{
%>

<li><%= item %></li>

<%
}
%>

</ul>

<%
}
%>

<br>

<a href="products">Continue Shopping</a>

</body>
</html>