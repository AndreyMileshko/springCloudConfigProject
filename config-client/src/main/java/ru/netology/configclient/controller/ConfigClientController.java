package ru.netology.configclient.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigClientController {

    @Value("${app.name:DefaultAppName}")
    private String appName;

    @Value("${app.description:Default description}")
    private String appDescription;

    @Value("${app.database.username:default_user}")
    private String dbUsername;

    @Value("${app.database.password:default_password}")
    private String dbPassword;

    @Value("${app.database.url:default_url}")
    private String dbUrl;

    @GetMapping("/config")
    public String getConfig() {
        return String.format("App Name: %s, Description: %s, DB Username: %s, DB Password: %s, DB URL: %s",
                appName, appDescription, dbUsername, dbPassword, dbUrl);
    }
}
