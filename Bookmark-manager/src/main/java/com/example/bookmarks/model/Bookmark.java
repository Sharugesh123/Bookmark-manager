package com.example.bookmarks.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bookmarks")
public class Bookmark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String url;

    // Constructors
    public Bookmark() {}

    public Bookmark(Long id, String title, String url) {
        this.id = id;
        this.title = title;
        this.url = url;
    }

    // Getters
    public Long getId()      { return id; }
    public String getTitle() { return title; }
    public String getUrl()   { return url; }

    // Setters
    public void setId(Long id)         { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setUrl(String url)     { this.url = url; }
}