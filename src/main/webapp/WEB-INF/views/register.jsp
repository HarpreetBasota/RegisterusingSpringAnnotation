<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
</head>
<body>
<h2>Register</h2>

<c:if test="${not empty error}">
    <p style="color:red;">${error}</p>
</c:if>

<form action="${pageContext.request.contextPath}/register" method="post">
    First Name: <input type="text" name="firstName" required/><br/>
    Last Name:  <input type="text" name="lastName" required/><br/>
    Username:   <input type="text" name="username" required/><br/>
    Password:   <input type="password" name="password" required/><br/>
    <input type="submit" value="Register"/>
</form>

<p><a href="${pageContext.request.contextPath}/login">Already registered? Login</a></p>
</body>
</html>
