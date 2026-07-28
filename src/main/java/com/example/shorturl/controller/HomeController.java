package com.example.shorturl.controller;

import com.example.shorturl.model.Link;
import com.example.shorturl.service.LinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private LinkService linkService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/shorten")
    public String shorten(@RequestParam String url,
                           @RequestParam(required = false) String alias,
                           Model model) {
        url = url == null ? null : url.trim();

        if (url == null || url.isEmpty() || !(url.startsWith("http://") || url.startsWith("https://"))) {
            model.addAttribute("error", "Введите корректную ссылку, начинающуюся с http:// или https://");
            return "index";
        }

        Link link = linkService.createLink(url, alias);
        if (link == null) {
            model.addAttribute("error", "Такой алиас уже занят, попробуйте другой");
            return "index";
        }

        model.addAttribute("shortUrl", "http://localhost:8080/" + link.getCode());
        return "index";
    }
}
