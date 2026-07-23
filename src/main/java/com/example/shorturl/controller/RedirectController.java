package com.example.shorturl.controller;

import com.example.shorturl.model.Link;
import com.example.shorturl.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
public class RedirectController {

    @Autowired
    private LinkRepository linkRepository;

    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        Link link = linkRepository.findByCode(code);
        if (link == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "link not found");
        }
        link.setClicks(link.getClicks() + 1);
        linkRepository.save(link);
        response.sendRedirect(link.getOriginalUrl());
    }
}
