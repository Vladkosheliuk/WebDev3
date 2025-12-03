<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.contacts.model.Contact" %>
<%@ page import="java.util.List" %>

<h2>Your Contacts</h2>

<table border="1">
    <tr>
        <th>First name</th>
        <th>Last name</th>
        <th>Phone</th>
        <th>Actions</th>
    </tr>

    <%
        List<Contact> contacts = (List<Contact>) request.getAttribute("contacts");
        for (Contact c : contacts) {
    %>
    <tr>
        <td><%= c.getFirstName() %></td>
        <td><%= c.getLastName() %></td>
        <td><%= c.getPhone() %></td>
        <td>
            <a href="editContact?id=<%= c.getId() %>">Edit</a> |
            <a href="deleteContact?id=<%= c.getId() %>">Delete</a>

        </td>
    </tr>
    <%
        }
    %>
</table>

<br>
<a href="addContact.jsp">Add new contact</a>
