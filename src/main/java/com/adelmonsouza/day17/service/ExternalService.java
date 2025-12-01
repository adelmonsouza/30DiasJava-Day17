package com.adelmonsouza.day17.service;

import org.springframework.stereotype.Service;

@Service
public class ExternalService {
    
    public String callExternalAPI() {
        // Simula chamada a API externa
        if (Math.random() > 0.6) {
            throw new RuntimeException("External service error");
        }
        return "External API response";
    }
}
