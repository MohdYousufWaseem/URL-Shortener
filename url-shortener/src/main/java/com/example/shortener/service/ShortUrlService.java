package com.example.shortener.service;

import com.example.shortener.entity.ShortUrl;
import com.example.shortener.repo.ShortUrlRepository;
import com.example.shortener.util.Base62;
import com.example.shortener.util.UrlNormalizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ShortUrlService {

    @Autowired
    private ShortUrlRepository shortUrlRepository;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    public ShortUrl createShortUrl(String url) {
        String normalized = UrlNormalizer.normalize(url);

        // Save new entity
        ShortUrl shortUrl = new ShortUrl();
        shortUrl.setOriginalUrl(normalized);

        shortUrl = shortUrlRepository.save(shortUrl);

        String code = Base62.encode(shortUrl.getId());
        shortUrl.setShortCode(code);

        shortUrlRepository.save(shortUrl);

        return shortUrl;
    }

    public String getOriginalUrl(String code) {
        ShortUrl shortUrl = shortUrlRepository.findByShortCode(code);
        if (shortUrl == null) {
            return null;
        }
        return shortUrl.getOriginalUrl();
    }
}
