package com.example.shorturl.controller;

import com.example.shorturl.model.Link;
import com.example.shorturl.repository.LinkRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RedirectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private LinkRepository linkRepository;

    @Test
    void redirectsToOriginalUrl() throws Exception {
        linkRepository.save(new Link("test123", "https://example.com"));

        mockMvc.perform(get("/test123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(header().string("Location", "https://example.com"));
    }

    @Test
    void returns404WhenCodeNotFound() throws Exception {
        mockMvc.perform(get("/doesnotexist"))
                .andExpect(status().isNotFound());
    }
}
