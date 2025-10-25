<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Products</title>
</head>
<body>
<h2>Product List</h2>
<table border="1">
    <tr><th>Product</th><th>Price</th><th>Action</th></tr>
    <%-- Example products, replace with database values --%>
    <tr>
        <td>Product 1</td>
        <td>$10</td>
        <td><a href="CartServlet?action=add&product=1">Add to Cart</a></td>
    </tr>
    <tr>
        <td>Product 2</td>
        <td>$20</td>
        <td><a href="CartServlet?action=add&product=2">Add to Cart</a></td>
    </tr>
</table>
<br>
<a href="cart.jsp">View Cart</a> | <a href="index.jsp">Home</a>
</body>
</html>
