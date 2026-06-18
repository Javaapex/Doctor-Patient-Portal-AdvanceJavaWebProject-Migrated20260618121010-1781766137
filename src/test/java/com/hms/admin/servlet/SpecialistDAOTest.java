package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Specialist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SpecialistDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private SpecialistDAO specialistDAO;

    @BeforeEach
    void setup() throws SQLException {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Specialist");
    }

    @Test
    void testAddSpecialist() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        when(pstmt.executeUpdate()).thenReturn(1);
        boolean result = specialistDAO.addSpecialist("Specialist");
        verify(pstmt, times(1)).setString(1, "Specialist");
        verify(pstmt, times(1)).executeUpdate();
        assertTrue(result);
    }

    @Test
    void testAddSpecialistFail() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        when(pstmt.executeUpdate()).thenThrow(SQLException.class);
        boolean result = specialistDAO.addSpecialist("Specialist");
        verify(pstmt, times(1)).setString(1, "Specialist");
        verify(pstmt, times(1)).executeUpdate();
        assertFalse(result);
    }

    @Test
    void testAddSpecialistNullInput() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        assertThrows(NullPointerException.class, () -> specialistDAO.addSpecialist(null));
    }

    @Test
    void testGetAllSpecialist() {
        List<Specialist> result = specialistDAO.getAllSpecialist();
        verify(pstmt, times(1)).executeQuery();
        assertEquals(1, result.size());
        Specialist specialist = result.get(0);
        assertEquals(1, specialist.getId());
        assertEquals("Specialist", specialist.getSpecialistName());
    }

    @Test
    void testGetAllSpecialistEmpty() {
        when(resultSet.next()).thenReturn(false);
        List<Specialist> result = specialistDAO.getAllSpecialist();
        verify(pstmt, times(1)).executeQuery();
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetAllSpecialistFail() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        when(pstmt.executeQuery()).thenThrow(SQLException.class);
        List<Specialist> result = specialistDAO.getAllSpecialist();
        verify(pstmt, times(1)).executeQuery();
        assertTrue(result.isEmpty());
    }
}