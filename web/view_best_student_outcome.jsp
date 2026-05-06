<%@page import="za.ac.tut.model.entity.Student"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>View Best Student Outcome Page</title>
    </head>
    <body>
        <h1>View Best Student Outcome</h1>

        <%
            Student student = (Student) request.getAttribute("student");

            if (student != null) {
        %>

        <p>Below are the details of the best student:</p>

        <table border="1">
            <tr>
                <td>ID:</td>
                <td><%= student.getId() %></td>
            </tr>
            <tr>
                <td>Name:</td>
                <td><%= student.getName() %></td>
            </tr>
            <tr>
                <td>Mark obtained (%):</td>
                <td><%= student.getMark() %></td>
            </tr>
        </table>

        <%
            } else {
        %>

        <p>No student found.</p>

        <%
            }
        %>

        <ol>
            <li><a href="menu.html">Menu Page</a></li>
            <li><a href="index.html">Home Page</a></li>
            <li><a href="LogoutServlet.do">Logout</a></li>
        </ol>
    </body>
</html>
