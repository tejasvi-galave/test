<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student List</title>
    <style>
        table { border-collapse: collapse; width: 40%; margin: 20px auto; }
        th, td { border: 1px solid #444; padding: 8px; text-align: center; }
        th { background-color: #f2f2f2; }
    </style>
</head>
<body>
<h2 align="center">Student List</h2>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Marks</th>
    </tr>

    <c:forEach var="std" items="${std}">
        <tr>
            <td>${std.id}</td>
            <td>${std.name}</td>
            <td>${std.email}</td>
            <td>${std.marks}</td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
