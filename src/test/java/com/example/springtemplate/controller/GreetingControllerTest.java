package com.example.springtemplate.controller;

import com.example.springtemplate.model.GreetingDto;
import com.example.springtemplate.services.GreetingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class GreetingControllerTest {

    private MockMvc mockMvc;

    @Mock
    private GreetingService greetingService;

    @InjectMocks
    private GreetingController greetingController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(greetingController).build();
    }

    @Test
    void testGetGreeting() throws Exception {
        // Given
        GreetingDto greetingDto = new GreetingDto(1, "Hello Test");
        when(greetingService.getGreeting()).thenReturn(greetingDto);

        // When & Then
        mockMvc.perform(get("/api/v1/greeting"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.greeting").value("Hello Test"));
    }
}
