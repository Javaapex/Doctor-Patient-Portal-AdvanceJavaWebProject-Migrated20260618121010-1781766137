package com.hms.admin.servlet;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Date;

public class AppointmentTest {

    private Appointment appointment;

    @BeforeEach
    public void setup() {
        appointment = new Appointment();
    }

    @Test
    public void testConstructorWithAllFields() {
        appointment = new Appointment(1, 1, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease 1", 1, "Address 1", "Active");
        assertEquals(1, appointment.getId());
        assertEquals(1, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease 1", appointment.getDiseases());
        assertEquals(1, appointment.getDoctorId());
        assertEquals("Address 1", appointment.getAddress());
        assertEquals("Active", appointment.getStatus());
    }

    @Test
    public void testConstructorWithUserIdAndOtherFields() {
        appointment = new Appointment(1, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease 1", 1, "Address 1", "Active");
        assertEquals(1, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease 1", appointment.getDiseases());
        assertEquals(1, appointment.getDoctorId());
        assertEquals("Address 1", appointment.getAddress());
        assertEquals("Active", appointment.getStatus());
    }

    @Test
    public void testConstructorWithNoFields() {
        appointment = new Appointment();
        assertEquals(0, appointment.getId());
        assertEquals(0, appointment.getUserId());
        assertEquals(null, appointment.getFullName());
        assertEquals(null, appointment.getGender());
        assertEquals(null, appointment.getAge());
        assertEquals(null, appointment.getAppointmentDate());
        assertEquals(null, appointment.getEmail());
        assertEquals(null, appointment.getPhone());
        assertEquals(null, appointment.getDiseases());
        assertEquals(0, appointment.getDoctorId());
        assertEquals(null, appointment.getAddress());
        assertEquals(null, appointment.getStatus());
    }

    @Test
    public void testGetId() {
        appointment.setId(1);
        assertEquals(1, appointment.getId());
    }

    @Test
    public void testSetId() {
        appointment.setId(1);
        assertEquals(1, appointment.getId());
    }

    @Test
    public void testGetUserId() {
        appointment.setUserId(1);
        assertEquals(1, appointment.getUserId());
    }

    @Test
    public void testSetUserId() {
        appointment.setUserId(1);
        assertEquals(1, appointment.getUserId());
    }

    @Test
    public void testGetFullName() {
        appointment.setFullName("John Doe");
        assertEquals("John Doe", appointment.getFullName());
    }

    @Test
    public void testSetFullName() {
        appointment.setFullName("John Doe");
        assertEquals("John Doe", appointment.getFullName());
    }

    @Test
    public void testGetGender() {
        appointment.setGender("Male");
        assertEquals("Male", appointment.getGender());
    }

    @Test
    public void testSetGender() {
        appointment.setGender("Male");
        assertEquals("Male", appointment.getGender());
    }

    @Test
    public void testGetAge() {
        appointment.setAge("30");
        assertEquals("30", appointment.getAge());
    }

    @Test
    public void testSetAge() {
        appointment.setAge("30");
        assertEquals("30", appointment.getAge());
    }

    @Test
    public void testGetAppointmentDate() {
        appointment.setAppointmentDate("2022-01-01");
        assertEquals("2022-01-01", appointment.getAppointmentDate());
    }

    @Test
    public void testSetAppointmentDate() {
        appointment.setAppointmentDate("2022-01-01");
        assertEquals("2022-01-01", appointment.getAppointmentDate());
    }

    @Test
    public void testGetEmail() {
        appointment.setEmail("john@example.com");
        assertEquals("john@example.com", appointment.getEmail());
    }

    @Test
    public void testSetEmail() {
        appointment.setEmail("john@example.com");
        assertEquals("john@example.com", appointment.getEmail());
    }

    @Test
    public void testGetPhone() {
        appointment.setPhone("1234567890");
        assertEquals("1234567890", appointment.getPhone());
    }

    @Test
    public void testSetPhone() {
        appointment.setPhone("1234567890");
        assertEquals("1234567890", appointment.getPhone());
    }

    @Test
    public void testGetDiseases() {
        appointment.setDiseases("Disease 1");
        assertEquals("Disease 1", appointment.getDiseases());
    }

    @Test
    public void testSetDiseases() {
        appointment.setDiseases("Disease 1");
        assertEquals("Disease 1", appointment.getDiseases());
    }

    @Test
    public void testGetDoctorId() {
        appointment.setDoctorId(1);
        assertEquals(1, appointment.getDoctorId());
    }

    @Test
    public void testSetDoctorId() {
        appointment.setDoctorId(1);
        assertEquals(1, appointment.getDoctorId());
    }

    @Test
    public void testGetAddress() {
        appointment.setAddress("Address 1");
        assertEquals("Address 1", appointment.getAddress());
    }

    @Test
    public void testSetAddress() {
        appointment.setAddress("Address 1");
        assertEquals("Address 1", appointment.getAddress());
    }

    @Test
    public void testGetStatus() {
        appointment.setStatus("Active");
        assertEquals("Active", appointment.getStatus());
    }

    @Test
    public void testSetStatus() {
        appointment.setStatus("Active");
        assertEquals("Active", appointment.getStatus());
    }
}