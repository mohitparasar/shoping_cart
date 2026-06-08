 package com.servlet;

import java.io.IOException;

import com.dao.UserDAO;
import com.model.User;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String email =
                req.getParameter("email");

        String password =
                req.getParameter("password");

        UserDAO dao = new UserDAO();

        User user =
                dao.loginUser(email,password);

        if(user != null) {

            HttpSession session =
                    req.getSession();

            session.setAttribute("user", user);

            resp.sendRedirect("home.jsp");

        } else {

            resp.sendRedirect("login.jsp");
        }
    }
}