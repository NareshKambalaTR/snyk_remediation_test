package com.example.snyktest.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Looks up a user by name. Deliberately vulnerable to SQL injection for testing. */
@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private static final String DB_URL = System.getenv().getOrDefault("DB_URL", "jdbc:h2:mem:test");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        try (Connection connection = DriverManager.getConnection(DB_URL);
             PreparedStatement statement = connection.prepareStatement("SELECT id, email FROM users WHERE name = ?")) {
            // SAFE: user input bound as a parameter.
            statement.setString(1, name);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    out.println(rows.getInt("id") + " " + rows.getString("email"));
                }
            }
        } catch (SQLException error) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lookup failed");
        }
    }
}
