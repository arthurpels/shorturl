package com.example.shorturl.controller;

import com.example.shorturl.model.Link;
import com.example.shorturl.repository.LinkRepository;
import com.example.shorturl.service.LinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class LinkController {

    @Autowired
    private LinkService linkService;

    @Autowired
    private LinkRepository linkRepository;

    @PostMapping("/api/links")
    public Link create(@RequestBody Map<String, String> body) {
        String url = body.get("url");
        return linkService.createLink(url);
    }

    @GetMapping("/api/links")
    public List<Link> getAll() {
        return linkRepository.findAll();
    }
}
