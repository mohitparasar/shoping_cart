 package com.servlet;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class CartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String product =
                req.getParameter("product");

        HttpSession session =
                req.getSession();

        ArrayList<String> cart =
                (ArrayList<String>)
                session.getAttribute("cart");

        if(cart == null) {
            cart = new ArrayList<>();
        }

        cart.add(product);

        session.setAttribute("cart", cart);

        resp.sendRedirect("cart.jsp");
    }
}