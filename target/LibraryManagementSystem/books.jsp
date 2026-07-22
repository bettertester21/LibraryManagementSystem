<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<html>

<head>

    <title>Books</title>

</head>

<body>

<h2>Book List</h2>

<table border="1">

    <tr>

        <th>ID</th>
        <th>Title</th>
        <th>Author</th>
        <th>Publisher</th>
        <th>Quantity</th>

    </tr>

    <c:forEach items="${books}" var="b">

        <tr>

            <td>${b.id}</td>

            <td>${b.title}</td>

            <td>${b.author}</td>

            <td>${b.publisher}</td>

            <td>${b.quantity}</td>

        </tr>

    </c:forEach>

</table>

</body>

</html>