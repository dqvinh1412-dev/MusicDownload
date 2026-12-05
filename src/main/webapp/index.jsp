<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head><meta charset="UTF-8"><title>Music Download</title><link rel="stylesheet" href="styles/main.css"></head>
<body>
<main>
    <h1>Music Download</h1>
    <c:if test="${cookie.firstName != null && not empty cookie.firstName.value}">
        <p>Welcome back, <c:out value="${cookie.firstName.value}" />!</p>
    </c:if>
    <p>Choose an album to register and download its MP3 files.</p>
    <table>
        <tr><th>Album</th><th>Artist</th><th></th></tr>
        <c:forEach var="product" items="${applicationScope.products}">
            <tr>
                <td><c:out value="${product.description}" /></td>
                <td><c:out value="${product.artist}" /></td>
                <td><a href="download?action=register&amp;productCode=${product.code}">View album</a></td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="download?action=viewCookies">View All Cookies</a></p>
</main>
</body>
</html>
