package com.example.url;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.security.SecureRandom;

@ApplicationScoped
public class UrlService {

    private static final String ALPHABET =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int CODE_LENGTH = 6;

    private final SecureRandom random = new SecureRandom();
    private final UrlRepository repository;

    public UrlService(UrlRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Url shorten(String targetUrl) {
        String code;
        do {
            code = generateCode();
        } while (repository.findByCode(code).isPresent());

        Url url = new Url();
        url.targetUrl = targetUrl;
        url.code = code;

        repository.persist(url);
        return url;
    }

    public Url resolve(String code) {
        return repository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Short URL not found"));
    }

    private String generateCode() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }
}
