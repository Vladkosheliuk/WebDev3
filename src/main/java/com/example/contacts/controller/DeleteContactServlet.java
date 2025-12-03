package com.example.contacts.controller;

import com.example.contacts.dao.ContactDao;
import com.example.contacts.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/deleteContact")
public class DeleteContactServlet extends HttpServlet {

    private ContactDao dao = new ContactDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        dao.deleteContact(id, user.getId());

        resp.sendRedirect("contacts");
    }
}
