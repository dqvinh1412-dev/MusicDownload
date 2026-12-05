<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head><meta charset="UTF-8"><title>Register</title><link rel="stylesheet" href="styles/main.css"></head>
<body>
<main>
    <h1>Register to download</h1>
    <p>Album: <c:out value="${requestScope.product.description}" /></p>
    <c:if test="${not empty requestScope.message}"><p class="message"><c:out value="${requestScope.message}" /></p></c:if>
    <form action="download" method="post">
        <label for="firstName">First name</label>
        <input id="firstName" name="firstName" value="${param.firstName}" required><br>
        <label for="email">Email</label>
        <input id="email" type="email" name="email" value="${param.email}" required><br>
        <input type="submit" value="Register">
    </form>
</main>
</body>
</html>
