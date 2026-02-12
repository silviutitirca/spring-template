package com.example.springtemplate.services;

import com.example.springtemplate.entities.Greeting;
import com.example.springtemplate.model.GreetingDto;
import com.example.springtemplate.repositories.GreetingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GreetingServiceTest {

    @Mock
    private GreetingRepository greetingRepository;

    @InjectMocks
    private GreetingServiceImpl greetingService;

    @Test
    void getGreeting_ShouldReturnGreetingDto_WhenGreetingsAreFound() {
        // Given
        Greeting greeting = new Greeting();
        greeting.setId(1);
        greeting.setGreeting("Hello World");
        List<Greeting> greetings = Collections.singletonList(greeting);
        when(greetingRepository.findAll()).thenReturn(greetings);

        // When
        GreetingDto result = greetingService.getGreeting();

        // Then
        assertEquals(1, result.getId());
        assertEquals("Hello World", result.getGreeting());
    }

    @Test
    void getGreeting_ShouldReturnNotFoundDto_WhenNoGreetingsAreFound() {
        // Given
        when(greetingRepository.findAll()).thenReturn(new ArrayList<>());

        // When
        GreetingDto result = greetingService.getGreeting();

        // Then
        assertNull(result.getId());
        assertEquals("not found", result.getGreeting());
    }
}
