package com.example.contacts.controller;

import com.example.contacts.dao.UserDao;
import com.example.contacts.model.User;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        boolean ok = userDao.register(new User(email, password));

        if (ok) {
            resp.sendRedirect("login.jsp");
        } else {
            req.setAttribute("error", "User already exists");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}
