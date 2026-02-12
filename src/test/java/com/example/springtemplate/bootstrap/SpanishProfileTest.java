package com.example.springtemplate.bootstrap;

import com.example.springtemplate.repositories.GreetingRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("spanish")
class SpanishProfileTest {

    @Autowired
    GreetingRepository greetingRepository;

    @Test
    void testHelloWorldSpanish() {
        long count = greetingRepository.count();
        assertThat(count).isGreaterThanOrEqualTo(1);
        assertThat(greetingRepository.findAll().get(0).getGreeting()).isEqualTo("Hola Mundo");
    }
}
