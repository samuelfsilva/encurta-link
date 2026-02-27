package com.encurtalink.service;

import com.encurtalink.model.ShortUrl;
import com.encurtalink.repository.ShortUrlRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Service
public class ShortUrlService {
    private final ShortUrlRepository repository;
    private final SecureRandom random = new SecureRandom();

    public ShortUrlService(ShortUrlRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ShortUrl create(String originalUrl) {
        String code = generateUniqueCode();
        ShortUrl shortUrl = new ShortUrl(originalUrl, code);
        return repository.save(shortUrl);
    }

    public ShortUrl findByCode(String code) {
        return repository.findByShortCode(code).orElse(null);
    }

    private String generateUniqueCode() {
        for (int i = 0; i < 10; i++) {
            String code = randomCode(6);
            if (repository.findByShortCode(code).isEmpty()) return code;
        }
        // fallback
        return Long.toUnsignedString(System.currentTimeMillis(), 36);
    }

    private String randomCode(int length) {
        byte[] bytes = new byte[length];
        random.nextBytes(bytes);
        String encoded = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        if (encoded.length() > length) return encoded.substring(0, length);
        return encoded;
    }
}
