<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head><meta charset="UTF-8"><title>Downloads</title><link rel="stylesheet" href="styles/main.css"></head>
<body>
<main>
    <h1>Downloads</h1>
    <p>Album: <c:out value="${sessionScope.product.description}" /></p>
    <p>Artist: <c:out value="${sessionScope.product.artist}" /></p>
    <p><a href="${sessionScope.product.mp3Url}">Play or download the MP3</a></p>
    <p><a href="download">Back to albums</a></p>
</main>
</body>
</html>
