package com.example.bookmarks.controller;

import com.example.bookmarks.model.Bookmark;
import com.example.bookmarks.service.BookmarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookmarks")
@CrossOrigin(origins = "*")
public class BookmarkController {

    @Autowired
    private BookmarkService service;

    @GetMapping
    public ResponseEntity<List<Bookmark>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PostMapping
    public ResponseEntity<Bookmark> add(@RequestBody Bookmark bookmark) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(bookmark));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bookmark> update(@PathVariable Long id, @RequestBody Bookmark bookmark) {
        return ResponseEntity.ok(service.update(id, bookmark));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Bookmark deleted successfully.");
    }
}