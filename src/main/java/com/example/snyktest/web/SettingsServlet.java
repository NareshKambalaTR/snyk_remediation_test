package com.example.snyktest.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.util.Map;

/** Accepts settings as YAML and returns them as JSON. Uses the vulnerable libraries. */
@WebServlet("/settings")
public class SettingsServlet extends HttpServlet {

    private static final Logger LOG = LogManager.getLogger(SettingsServlet.class);
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Logging request data with log4j-core 2.14.1 is exploitable through Log4Shell.
        LOG.info("Settings update from {}", request.getHeader("User-Agent"));

        Object settings = new Yaml().load(request.getInputStream());
        response.setContentType("application/json");
        MAPPER.writeValue(response.getOutputStream(), Map.of("settings", String.valueOf(settings)));
    }
}
