package com.example.shortener.util;

public class UrlNormalizer {

    public static String normalize(String url) {
        if (url == null) {
            return null;
        }
        // Remove trailing slash
        if (url.endsWith("/")) {
            return url.substring(0, url.length() - 1);
        }
        return url;
    }
}
