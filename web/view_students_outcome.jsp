<%@page import="java.util.List"%>
<%@page import="za.ac.tut.model.entity.Student"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>View Students Outcome Page</title>
    </head>
    <body>
        <h1>View Students Outcome</h1>

        <%
            List<Student> students = (List<Student>) request.getAttribute("students");
        %>

        <p>Below are the students:</p>

        <table border="1">
            <tr>
                <th>No.</th>
                <th>ID</th>
                <th>Name</th>
                <th>Mark</th>
            </tr>

            <%
                if (students != null && !students.isEmpty()) {
                    Student s;
                    Long id;
                    String name;
                    Integer mark;

                    for (int i = 0; i < students.size(); i++) {
                        s = students.get(i);
                        id = s.getId();
                        name = s.getName();
                        mark = s.getMark();
            %>
            <tr>
                <td><%= i + 1 %></td>
                <td><%= id %></td>
                <td><%= name %></td>
                <td><%= mark %></td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="4">No students found.</td>
            </tr>
            <%
                }
            %>
        </table>

        <ol>
            <li><a href="menu.html">Menu Page</a></li>
            <li><a href="index.html">Home Page</a></li>
            <li><a href="LogoutServlet.do">Logout</a></li>
        </ol>
    </body>
</html>
