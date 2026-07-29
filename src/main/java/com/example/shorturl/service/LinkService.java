package com.example.shorturl.service;

import com.example.shorturl.model.Link;
import com.example.shorturl.repository.LinkRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class LinkService {

    private static final Logger log = LoggerFactory.getLogger(LinkService.class);

    private static final String CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private final LinkRepository linkRepository;

    @Value("${shorturl.code-length}")
    private int codeLength;

    public LinkService(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }

    public Link createLink(String originalUrl) {
        return createLink(originalUrl, null);
    }

    public Link createLink(String originalUrl, String alias) {
        String code;
        if (alias != null && !alias.isEmpty()) {
            if (linkRepository.findByCode(alias) != null) {
                log.info("alias {} is already taken", alias);
                return null;
            }
            code = alias;
        } else {
            code = generateCode();
        }

        Link link = new Link(code, originalUrl);
        log.info("creating short link {} -> {}", code, originalUrl);
        return linkRepository.save(link);
    }

    private String generateCode() {
        String code = randomCode();
        while (linkRepository.findByCode(code) != null) {
            code = randomCode();
        }
        return code;
    }

    private String randomCode() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < codeLength; i++) {
            sb.append(CHARS.charAt(random.nextInt(CHARS.length())));
        }
        return sb.toString();
    }
}
