package com.hashim.urlshortener;

import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class LinkController {
    private final LinkService service;
    public LinkController(LinkService service) {
        this.service = service;
    }
    @PostMapping("/api/links")
    public String create(@RequestParam String url) {
        return "http://localhost:8080/" + service.shorten(url);
    }
    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        String url = service.find(code);
        if (url == null) return ResponseEntity.notFound().build();
        return ResponseEntity.status(302).location(URI.create(url)).build();
    }
}
