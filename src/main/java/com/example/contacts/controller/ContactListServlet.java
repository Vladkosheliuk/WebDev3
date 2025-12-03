package com.example.contacts.controller;

import com.example.contacts.dao.ContactDao;
import com.example.contacts.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/contacts")
public class ContactListServlet extends HttpServlet {

    private ContactDao dao;

    @Override
    public void init() {
        dao = new ContactDao();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        req.setAttribute("contacts", dao.getContacts(user.getId()));
        req.getRequestDispatcher("contacts.jsp").forward(req, resp);
    }
}
