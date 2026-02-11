package com.example.springtemplate.repositories;

import com.example.springtemplate.entities.Greeting;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class GreetingRepositoryTest {

    @Autowired
    private GreetingRepository greetingRepository;

    @Test
    void testCreateGreeting() {
        Greeting greeting = new Greeting("Hello, World!");
        Greeting savedGreeting = greetingRepository.save(greeting);

        assertThat(savedGreeting).isNotNull();
        assertThat(savedGreeting.getId()).isNotNull();
        assertThat(savedGreeting.getGreeting()).isEqualTo("Hello, World!");
    }

    @Test
    void testReadGreeting() {
        Greeting greeting = new Greeting("Bonjour!");
        Greeting savedGreeting = greetingRepository.save(greeting);

        Optional<Greeting> foundGreeting = greetingRepository.findById(savedGreeting.getId());
        assertThat(foundGreeting).isPresent();
        assertThat(foundGreeting.get().getGreeting()).isEqualTo("Bonjour!");
    }

    @Test
    void testUpdateGreeting() {
        Greeting greeting = new Greeting("Hola!");
        Greeting savedGreeting = greetingRepository.save(greeting);

        savedGreeting.setGreeting("Hola Amigo!");
        Greeting updatedGreeting = greetingRepository.save(savedGreeting);

        assertThat(updatedGreeting.getGreeting()).isEqualTo("Hola Amigo!");
    }

    @Test
    void testDeleteGreeting() {
        Greeting greeting = new Greeting("Ciao!");
        Greeting savedGreeting = greetingRepository.save(greeting);

        greetingRepository.deleteById(savedGreeting.getId());

        Optional<Greeting> foundGreeting = greetingRepository.findById(savedGreeting.getId());
        assertThat(foundGreeting).isNotPresent();
    }
    
    @Test
    void testFindAllGreetings() {
        Greeting g1 = new Greeting("Hi");
        Greeting g2 = new Greeting("Hey");
        greetingRepository.save(g1);
        greetingRepository.save(g2);

        List<Greeting> all = greetingRepository.findAll();
        assertThat(all).hasSize(2);
        assertThat(all).extracting(Greeting::getGreeting)
                .containsExactlyInAnyOrder("Hi", "Hey");
    }
}
