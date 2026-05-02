package com.klef.fsad.exam.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> home() {
        Map<String, String> response = new LinkedHashMap<>();
        response.put("message", "Shipment Management System is running");
        response.put("api", "/api/shipments");
        response.put("post", "POST /api/shipments");
        response.put("put", "PUT /api/shipments/{shipmentId}");
        return ResponseEntity.ok(response);
    }
}