package com.encurtalink.controller;

import com.encurtalink.model.ShortUrl;
import com.encurtalink.service.ShortUrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URI;
import java.util.Map;

@RestController
public class ShortUrlController {
    private final ShortUrlService service;

    public ShortUrlController(ShortUrlService service) {
        this.service = service;
    }

    @PostMapping("/api/shorten")
    public ResponseEntity<?> shorten(@RequestBody Map<String, String> body) {
        String url = body.get("url");
        if (url == null || url.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "url is required"));
        }
        ShortUrl shortUrl = service.create(url);
        String shortLink = "/" + shortUrl.getShortCode();
        return ResponseEntity.created(URI.create(shortLink)).body(Map.of(
                "shortCode", shortUrl.getShortCode(),
                "shortLink", shortLink
        ));
    }

    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        ShortUrl s = service.findByCode(code);
        if (s == null) {
            response.sendError(404);
            return;
        }
        response.sendRedirect(s.getOriginalUrl());
    }
}
