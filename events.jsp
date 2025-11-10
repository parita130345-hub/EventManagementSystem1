<%-- 
    Document   : events
    Created on : Nov 10, 2025, 7:25:43?PM
    Author     : parit
--%>

 <%@ page import="java.util.*,java.text.SimpleDateFormat" %>
<%
  List events = (List)request.getAttribute("events");
  String userName = (String)session.getAttribute("userName");
%>
<html><head><title>Events</title></head><body>
<h2>Events</h2>
<% if (userName != null) { %>
  Welcome, <b><%= userName %></b> | <a href="logout">Logout</a> | <a href="addEvent.jsp">Add Event</a>
<% } else { %>
  <a href="login.jsp">Login</a>
<% } %>

<hr>
<% if(events==null || events.size()==0) { %>
  <p>No events available.</p>
<% } else { 
   SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
   for(Object o : events) {
     Map e = (Map) o;
%>
  <div style="border:1px solid #ccc; padding:10px; margin:10px 0;">
    <h3><%= e.get("title") %></h3>
    <p><%= e.get("description") %></p>
    <p><strong>Date:</strong> <%= e.get("date") %> | <strong>Venue:</strong> <%= e.get("venue") %></p>
  </div>
<% } } %>
</body></html>

