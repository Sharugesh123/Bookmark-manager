package com.example.bookmarks.service;

import com.example.bookmarks.model.Bookmark;
import com.example.bookmarks.repository.BookmarkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookmarkService {

    @Autowired
    private BookmarkRepository repo;

    public List<Bookmark> getAll() {
        return repo.findAll();
    }

    public Bookmark add(Bookmark b) {
        return repo.save(b);
    }

    public Bookmark update(Long id, Bookmark updated) {
        Bookmark existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Bookmark not found with id: " + id));
        existing.setTitle(updated.getTitle());
        existing.setUrl(updated.getUrl());
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Bookmark not found with id: " + id);
        }
        repo.deleteById(id);
    }
}