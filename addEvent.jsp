<%-- 
    Document   : addEvent
    Created on : Nov 10, 2025, 7:26:15 PM
    Author     : parit
--%>

 <%@ page contentType="text/html;charset=UTF-8" %>
<%
 String userName = (String)session.getAttribute("userName");
 if (userName == null) {
   response.sendRedirect("login.jsp");
   return;
 }
%>
<html><head><title>Add Event</title></head>
<body>
<h2>Add Event</h2>
<form action="addEvent" method="post">
  Title: <input name="title" required><br>
  Description:<br>
  <textarea name="description" rows="4" cols="40"></textarea><br>
  Event Date: <input name="event_date" type="date" required><br>
  Venue: <input name="venue"><br>
  <button type="submit">Add Event</button>
</form>
<a href="events">Back to Events</a>
</body></html>

