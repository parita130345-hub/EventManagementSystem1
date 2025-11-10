<%-- 
    Document   : register
    Created on : Nov 10, 2025, 7:24:35 PM
    Author     : parit
--%>

 <%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Register</title></head>
<body>
<h2>Register</h2>
<form action="register" method="post">
  Name: <input name="name" required><br>
  Email: <input name="email" type="email" required><br>
  Password: <input name="password" type="password" required><br>
  Phone: <input name="phone"><br>
  <button type="submit">Register</button>
</form>
<a href="login.jsp">Login</a>
</body></html>
