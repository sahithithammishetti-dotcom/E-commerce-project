<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Checkout</title>
</head>
<body>
<h2>Checkout</h2>
<form action="CheckoutServlet" method="post">
    Name: <input type="text" name="name" required><br><br>
    Address: <textarea name="address" required></textarea><br><br>
    Payment Method:
    <select name="payment">
        <option value="card">Credit Card</option>
        <option value="cod">Cash on Delivery</option>
    </select><br><br>
    <input type="submit" value="Place Order">
</form>
<a href="cart.jsp">Back to Cart</a> | <a href="index.jsp">Home</a>
</body>
</html>
