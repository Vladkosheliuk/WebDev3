<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.contacts.model.Contact" %>

<%
    Contact c = (Contact) request.getAttribute("contact");
%>

<h2>Edit Contact</h2>

<form action="editContact" method="post">

    <input type="hidden" name="id" value="<%= c.getId() %>">

    First name: <input name="firstName" value="<%= c.getFirstName() %>"><br><br>
    Last name: <input name="lastName" value="<%= c.getLastName() %>"><br><br>
    Phone: <input name="phone" value="<%= c.getPhone() %>"><br><br>

    <button type="submit">Save</button>
</form>

<br>
<a href="contacts">Contacts</a>
