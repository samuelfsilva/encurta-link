package com.encurtalink;

import com.encurtalink.model.ShortUrl;
import com.encurtalink.service.ShortUrlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class ShortUrlServiceTest {
    @Autowired
    ShortUrlService service;

    @Test
    void shortenAndRetrieve() {
        ShortUrl s = service.create("https://example.com/test");
        assertThat(s).isNotNull();
        assertThat(s.getShortCode()).isNotNull();

        ShortUrl found = service.findByCode(s.getShortCode());
        assertThat(found).isNotNull();
        assertThat(found.getOriginalUrl()).isEqualTo("https://example.com/test");
    }
}
