 package com.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.dao.ProductDAO;
import com.model.Product;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        ProductDAO dao = new ProductDAO();

        ArrayList<Product> products =
                dao.getAllProducts();

        req.setAttribute("products", products);

        RequestDispatcher rd =
                req.getRequestDispatcher("products.jsp");

        rd.forward(req, resp);
    }
}