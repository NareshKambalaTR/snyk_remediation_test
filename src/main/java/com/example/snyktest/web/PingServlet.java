package com.example.snyktest.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStream;

/** Pings a host. Deliberately vulnerable to command injection for testing. */
@WebServlet("/ping")
public class PingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String host = request.getParameter("host");

        // VULNERABLE: user input passed to a shell.
        Process process = Runtime.getRuntime().exec(new String[] {"sh", "-c", "ping -c 1 " + host});
        response.setContentType("text/plain");
        try (InputStream output = process.getInputStream()) {
            output.transferTo(response.getOutputStream());
        }
    }
}
