package servlets;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Map;
import utils.Database;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String payment = request.getParameter("payment");

        HttpSession session = request.getSession();
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("cart.jsp?error=empty");
            return;
        }

        try (Connection con = Database.getConnection()) {
            double total = 0.0;
            // In real project, calculate total from product prices in DB
            for (int qty : cart.values()) {
                total += qty * 10; // placeholder price
            }

            String sql = "INSERT INTO orders(user_id,total,status) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, 1); // placeholder user_id
            ps.setDouble(2, total);
            ps.setString(3, "Pending");
            ps.executeUpdate();

            session.removeAttribute("cart");
            response.sendRedirect("index.jsp?success=order_placed");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("cart.jsp?error=exception");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("cart.jsp");
    }
}
