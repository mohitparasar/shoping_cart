<%@ page import="java.util.ArrayList"%>
<%@ page import="com.model.Product"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Products</title>
</head>
<body>

<h2>Available Products</h2>

<%
ArrayList<Product> products =
(ArrayList<Product>)request.getAttribute("products");

if(products != null)
{
%>

<table border="1">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Price</th>
    <th>Action</th>
</tr>

<%
for(Product p : products)
{
%>

<tr>
    <td><%= p.getId() %></td>
    <td><%= p.getName() %></td>
    <td><%= p.getPrice() %></td>

    <td>

        <form action="cart" method="post">

            <input type="hidden"
                   name="product"
                   value="<%= p.getName() %>">

            <input type="submit"
                   value="Add To Cart">

        </form>

    </td>
</tr>

<%
}
%>

</table>

<%
}
%>

<br>

<a href="cart.jsp">Go To Cart</a>

</body>
</html>