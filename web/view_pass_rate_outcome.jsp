<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>View Pass Rate Outcome Page</title>
    </head>
    <body>
        <h1>View Pass Rate Outcome</h1>

        <%
            Double passRate = (Double) request.getAttribute("passRate");
        %>

        <p>
            The pass rate is <b><%= String.format("%.2f", passRate) %>%</b>.
        </p>

        <ol>
            <li><a href="menu.html">Menu Page</a></li>
            <li><a href="index.html">Home Page</a></li>
            <li><a href="LogoutServlet.do">Logout</a></li>
        </ol>
    </body>
</html>
