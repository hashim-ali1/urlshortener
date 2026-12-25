package com.hashim.urlshortener;

import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class LinkService {
    private final LinkRepository repository;

    public LinkService(LinkRepository repository) {
        this.repository = repository;
    }

    public String shorten(String url) {
        String code = UUID.randomUUID().toString().substring(0, 6);
        repository.save(new Link(code, url));
        return code;
    }

    public String find(String code) {
        return repository.findByCode(code).map(Link::getUrl).orElse(null);
    }
}
















