package com.zjgsu.sjs.catalog.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/catalog")
public class CatalogInfoController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/port")
    public Map<String, Object> port() {
        Map<String, Object> data = new HashMap<>();
        data.put("service", "catalog-service");
        data.put("port", port);
        return data;
    }
}
