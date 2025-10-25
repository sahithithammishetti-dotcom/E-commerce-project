<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Shopping Cart</title>
</head>
<body>
<h2>Your Cart</h2>
<table border="1">
    <tr><th>Product</th><th>Quantity</th><th>Price</th><th>Action</th></tr>
    <%-- Example items, replace with session/cart data --%>
    <tr>
        <td>Product 1</td>
        <td>2</td>
        <td>$20</td>
        <td><a href="CartServlet?action=remove&product=1">Remove</a></td>
    </tr>
</table>
<br>
<a href="checkout.jsp">Checkout</a> | <a href="products.jsp">Continue Shopping</a>
</body>
</html>
