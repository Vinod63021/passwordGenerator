<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Password Result</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
    <h2 class="text-center mb-4">🔐 Generated Password</h2>

    <div class="alert alert-success text-center">
        <strong><%= request.getAttribute("generatedPassword") %></strong>
    </div>

    <div class="text-center">
        <a href="index.html" class="btn btn-primary">Generate Another</a>
    </div>
</body>
</html>
