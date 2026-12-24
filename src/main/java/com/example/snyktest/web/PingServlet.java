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

        // SAFETY: use ProcessBuilder to avoid shell invocation.
        ProcessBuilder pb = new ProcessBuilder("ping", "-c", "1", host);
        Process process = pb.start();

        response.setContentType("text/plain");
        try (InputStream output = process.getInputStream()) {
            output.transferTo(response.getOutputStream());
        }
    }
}
