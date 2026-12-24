package com.example.snyktest.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Serves report files. Deliberately vulnerable to path traversal for testing. */
@WebServlet("/files")
public class FileDownloadServlet extends HttpServlet {

    private static final String REPORTS_DIR = "/var/app/reports";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String fileName = request.getParameter("file");
        if (fileName == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        // Resolve the requested file against the reports directory and normalize the path
        Path basePath = Paths.get(REPORTS_DIR).toAbsolutePath().normalize();
        Path requestedPath = basePath.resolve(fileName).normalize();

        // Ensure the requested path is within the reports directory
        if (!requestedPath.startsWith(basePath) || !Files.isRegularFile(requestedPath)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        response.setContentType("application/octet-stream");
        Files.copy(requestedPath, response.getOutputStream());
    }
}
