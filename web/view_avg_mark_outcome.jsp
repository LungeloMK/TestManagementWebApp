<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>View Average Mark Outcome Page</title>
    </head>
    <body>
        <h1>View Average Mark Outcome</h1>

        <%
            Double avgMark = (Double) request.getAttribute("avgMark");
        %>

        <p>
            The average mark is <b><%= String.format("%.2f", avgMark) %>%</b>.
        </p>

        <ol>
            <li><a href="menu.html">Menu Page</a></li>
            <li><a href="index.html">Home Page</a></li>
            <li><a href="LogoutServlet.do">Logout</a></li>
        </ol>
    </body>
</html>
