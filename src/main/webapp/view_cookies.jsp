<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head><meta charset="UTF-8"><title>Cookies</title><link rel="stylesheet" href="styles/main.css"></head>
<body>
<main>
    <h1>Cookies</h1>
    <c:choose>
        <c:when test="${empty cookie}"><p>No cookies were sent by the browser.</p></c:when>
        <c:otherwise>
            <table><tr><th>Name</th><th>Value</th></tr>
                <c:forEach var="item" items="${cookie}">
                    <tr><td><c:out value="${item.key}" /></td><td><c:out value="${item.value.value}" /></td></tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
    <p><a href="download?action=deleteCookies">Delete All Persistent Cookies</a></p>
    <p><a href="download">Back to albums</a></p>
</main>
</body>
</html>
