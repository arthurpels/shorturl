package com.example.shorturl.service;

import com.example.shorturl.model.Link;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@SpringBootTest
class LinkServiceTest {

    @Autowired
    private LinkService linkService;

    @Test
    void createLinkGeneratesCode() {
        Link link = linkService.createLink("https://example.com");

        assertNotNull(link.getCode());
        assertEquals(6, link.getCode().length());
        assertEquals("https://example.com", link.getOriginalUrl());
    }

    @Test
    void createLinkWithCustomAlias() {
        Link link = linkService.createLink("https://example.com", "my-alias-1");

        assertEquals("my-alias-1", link.getCode());
    }

    @Test
    void createLinkWithTakenAliasReturnsNull() {
        linkService.createLink("https://example.com", "taken-alias");
        Link link = linkService.createLink("https://another.com", "taken-alias");

        assertNull(link);
    }
}
