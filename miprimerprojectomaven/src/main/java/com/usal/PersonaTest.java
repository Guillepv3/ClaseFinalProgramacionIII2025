package com.usal;

import static org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonaTest {
    @Test
    void fromString_ShouldReturnPersona_WhenInputIsValid() {
        // AAA (Arrange, Act, Assert)
        // Arrange
        // Act
        String input = "Juan,Garcia";
        Persona persona = Persona.fromCSVString(input);
        // Assert
        assertNotNull(persona);
        assertEquals("Juan", persona.getNombre());
        assertEquals("Garcia", persona.getApellido());
    }
}

