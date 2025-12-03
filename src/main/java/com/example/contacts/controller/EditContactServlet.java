package com.example.contacts.controller;

import com.example.contacts.dao.ContactDao;
import com.example.contacts.model.Contact;
import com.example.contacts.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/editContact")
public class EditContactServlet extends HttpServlet {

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
        Contact c = dao.getContactById(id, user.getId());

        req.setAttribute("contact", c);
        req.getRequestDispatcher("editContact.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = (User) req.getSession().getAttribute("user");

        int id = Integer.parseInt(req.getParameter("id"));
        String fn = req.getParameter("firstName");
        String ln = req.getParameter("lastName");
        String ph = req.getParameter("phone");

        dao.updateContact(new Contact(id, user.getId(), fn, ln, ph));

        resp.sendRedirect("contacts");
    }
}
