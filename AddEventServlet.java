/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author parit
 */
 

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/addEvent")
public class AddEventServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String title = req.getParameter("title");
        String desc = req.getParameter("description");
        String date = req.getParameter("event_date");
        String venue = req.getParameter("venue");

        String sql = "INSERT INTO event (title,description,event_date,venue) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, title);
            pst.setString(2, desc);
            pst.setDate(3, java.sql.Date.valueOf(date)); // expects yyyy-mm-dd
            pst.setString(4, venue);
            pst.executeUpdate();
            resp.sendRedirect("events");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("addEvent.jsp?error=1");
        }
    }
}
