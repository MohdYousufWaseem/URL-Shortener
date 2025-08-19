package com.example.shortener.controller;

import com.example.shortener.dto.UrlRequest;
import com.example.shortener.entity.ShortUrl;
import com.example.shortener.service.ShortUrlService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class UrlController {

    @Autowired
    private ShortUrlService shortUrlService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("urlRequest", new UrlRequest());
        return "index";
    }

    @PostMapping("/shorten")
    public String shortenUrl(@ModelAttribute("urlRequest") UrlRequest request,
                             HttpServletRequest httpRequest,
                             Model model) {
        ShortUrl shortUrl = shortUrlService.createShortUrl(request.getUrl());

        String baseUrl = httpRequest.getScheme() + "://" +
                httpRequest.getServerName() +
                ":" + httpRequest.getServerPort();

        String fullShortUrl = baseUrl + "/" + shortUrl.getShortCode();

        model.addAttribute("shortUrl", shortUrl);
        model.addAttribute("fullShortUrl", fullShortUrl);

        return "result";
    }


    @GetMapping("/{code}")
    public String redirect(@PathVariable("code") String code) {
        String originalUrl = shortUrlService.getOriginalUrl(code);
        if (originalUrl == null) {
            return "not-found";
        }
        return "redirect:" + originalUrl;
    }
}
