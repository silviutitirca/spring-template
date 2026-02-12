package com.example.springtemplate.bootstrap;

import com.example.springtemplate.entities.Greeting;
import com.example.springtemplate.repositories.GreetingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("spanish")
public class InitSpanishGreeting implements CommandLineRunner {

    private final GreetingRepository greetingRepository;

    public InitSpanishGreeting(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        greetingRepository.save(new Greeting("Hola Mundo"));
    }
}
