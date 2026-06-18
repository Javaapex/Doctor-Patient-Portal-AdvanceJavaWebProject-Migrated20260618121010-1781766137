package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInject;

    @BeforeEach
    void setup() {
        specialistInject = new Specialist();
    }

    @Test
    void testConstructor_NoArgs() {
        Specialist specialist = new Specialist();
        assertEquals(0, specialist.getId());
        assertEquals(null, specialist.getSpecialistName());
    }

    @Test
    void testConstructor_TwoArgs() {
        Specialist specialist = new Specialist(1, "Specialist Name");
        assertEquals(1, specialist.getId());
        assertEquals("Specialist Name", specialist.getSpecialistName());
    }

    @Test
    void testGetId() {
        Specialist specialist = new Specialist(1, "Specialist Name");
        assertEquals(1, specialist.getId());
    }

    @Test
    void testSetId() {
        Specialist specialist = new Specialist(1, "Specialist Name");
        specialist.setId(2);
        assertEquals(2, specialist.getId());
    }

    @Test
    void testGetSpecialistName() {
        Specialist specialist = new Specialist(1, "Specialist Name");
        assertEquals("Specialist Name", specialist.getSpecialistName());
    }

    @Test
    void testSetSpecialistName() {
        Specialist specialist = new Specialist(1, "Specialist Name");
        specialist.setSpecialistName("New Specialist Name");
        assertEquals("New Specialist Name", specialist.getSpecialistName());
    }

    @Test
    void testSetId_Null() {
        Specialist specialist = new Specialist(1, "Specialist Name");
        assertThrows(NullPointerException.class, () -> specialist.setId(null));
    }

    @Test
    void testSetSpecialistName_Null() {
        Specialist specialist = new Specialist(1, "Specialist Name");
        assertThrows(NullPointerException.class, () -> specialist.setSpecialistName(null));
    }
}