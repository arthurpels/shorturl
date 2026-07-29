package com.example.shorturl.controller;

import com.example.shorturl.model.Link;
import com.example.shorturl.repository.LinkRepository;
import com.example.shorturl.service.LinkService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class LinkController {

    private final LinkService linkService;
    private final LinkRepository linkRepository;

    public LinkController(LinkService linkService, LinkRepository linkRepository) {
        this.linkService = linkService;
        this.linkRepository = linkRepository;
    }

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
