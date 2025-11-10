/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author parit
 */
  

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/events")
public class EventListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Map<String,Object>> events = new ArrayList<>();
        String sql = "SELECT id,title,description,event_date,venue FROM event ORDER BY event_date DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Map<String,Object> e = new HashMap<>();
                e.put("id", rs.getInt("id"));
                e.put("title", rs.getString("title"));
                e.put("description", rs.getString("description"));
                e.put("date", rs.getDate("event_date"));
                e.put("venue", rs.getString("venue"));
                events.add(e);
            }
            req.setAttribute("events", events);
            req.getRequestDispatcher("events.jsp").forward(req, resp);
        } catch (Exception ex) {
            ex.printStackTrace();
            resp.getWriter().println("Error loading events");
        }
    }
}

