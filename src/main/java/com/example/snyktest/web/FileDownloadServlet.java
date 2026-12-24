package com.example.snyktest.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

/** Serves report files. Deliberately vulnerable to path traversal for testing. */
@WebServlet("/files")
public class FileDownloadServlet extends HttpServlet {

    private static final String REPORTS_DIR = "/var/app/reports";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String fileName = request.getParameter("file");

        // VULNERABLE: "../" in the parameter escapes the reports directory.
        File file = new File(REPORTS_DIR, fileName);
        if (!file.isFile()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        response.setContentType("application/octet-stream");
        Files.copy(file.toPath(), response.getOutputStream());
    }
}
