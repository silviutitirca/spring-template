package com.example.springtemplate.services;

import com.example.springtemplate.entities.Greeting;
import com.example.springtemplate.model.GreetingDto;
import com.example.springtemplate.repositories.GreetingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GreetingServiceImpl implements GreetingService {

    private final GreetingRepository greetingRepository;

    public GreetingServiceImpl(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

    @Override
    public GreetingDto getGreeting() {
        List<Greeting> greetings = greetingRepository.findAll();
        Greeting greeting;
        if (greetings.isEmpty()) {
            greeting = new Greeting();
            greeting.setGreeting("not found");
        } else {
            greeting = greetings.get(0);
        }
        return mapToDto(greeting);
    }

    private GreetingDto mapToDto(Greeting greeting) {
        GreetingDto dto = new GreetingDto();
        dto.setId(greeting.getId());
        dto.setGreeting(greeting.getGreeting());
        return dto;
    }
}
