package com.helpdesk.microservicio_asignaciones.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class UsuarioClient {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "usuarioService", fallbackMethod = "usuarioFallback")
    @Retry(name = "usuarioService", fallbackMethod = "usuarioFallback")
    public Map obtenerUsuario(Long id) {
        String url = "http://microservicio-usuarios/api/usuarios/" + id;
        return restTemplate.getForObject(url, Map.class);
    }

    public Map usuarioFallback(Long id, Throwable t) {
        Map<String, Object> fallback = new HashMap<>();
        fallback.put("id", id);
        fallback.put("nombre", "No fue posible consultar el servicio. Intente nuevamente.");
        return fallback;
    }
}