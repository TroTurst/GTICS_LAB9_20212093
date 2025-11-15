package com.example.cleinte.service;

import com.example.cleinte.dto.ProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class ProductService {

    @Autowired
    private RestTemplate restTemplate;

    private final String API_URL = "http://localhost:8080/api/product";

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        String auth = "root:root";
        byte[] encodedAuth = Base64.getEncoder().encode(auth.getBytes(StandardCharsets.UTF_8));
        String authHeader = "Basic " + new String(encodedAuth);
        headers.set("Authorization", authHeader);
        return headers;
    }

    public ProductDto[] listarProductos() {
        HttpEntity<String> entity = new HttpEntity<>(createHeaders());
        ResponseEntity<ProductDto[]> response = restTemplate.exchange(
                API_URL,
                HttpMethod.GET,
                entity,
                ProductDto[].class
        );
        return response.getBody();
    }

    public ProductDto buscarProductoPorId(Integer id) {
        try {
            HttpEntity<String> entity = new HttpEntity<>(createHeaders());
            ResponseEntity<ProductDto> response = restTemplate.exchange(
                    API_URL + "/" + id,
                    HttpMethod.GET,
                    entity,
                    ProductDto.class
            );
            return response.getBody();
        } catch (Exception e) {
            return null;
        }
    }
}