package com.example.shorturl.controller;

import com.example.shorturl.model.Link;
import com.example.shorturl.repository.LinkRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
public class RedirectController {

    private static final Logger log = LoggerFactory.getLogger(RedirectController.class);

    private final LinkRepository linkRepository;

    public RedirectController(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }

    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        Link link = linkRepository.findByCode(code);
        if (link == null) {
            log.info("no link found for code {}", code);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "link not found");
        }
        link.setClicks(link.getClicks() + 1);
        linkRepository.save(link);
        log.info("redirecting {} -> {}", code, link.getOriginalUrl());
        response.sendRedirect(link.getOriginalUrl());
    }
}
