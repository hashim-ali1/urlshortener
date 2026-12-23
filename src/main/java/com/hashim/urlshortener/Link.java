package com.hashim.urlshortener;

import jakarta.persistence.*;

@Entity
@Table(name = "links")
public class Link {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code;
    private String url;

    protected Link() {}

    public Link(String code, String url) {
        this.code = code;
        this.url = url;
    }

    public String getUrl() { return url; }
}