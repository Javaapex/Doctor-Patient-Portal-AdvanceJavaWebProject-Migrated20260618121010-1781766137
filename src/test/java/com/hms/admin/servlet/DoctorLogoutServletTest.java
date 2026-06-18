package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.admin.model.Doctor;
import com.hms.admin.model.Log;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class DoctorLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private DoctorLogoutServlet doctorLogoutServlet;

    @BeforeEach
    public void setup() {
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void removeAttribute(String name) {
            }

            @Override
            public Object getAttribute(String name) {
                return null;
            }

            @Override
            public void setAttribute(String name, Object value) {
            }
        });
    }

    @Test
    public void testDoGet_DoctorLogoutSuccessful() throws ServletException, IOException {
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void removeAttribute(String name) {
            }

            @Override
            public Object getAttribute(String name) {
                return new Doctor();
            }

            @Override
            public void setAttribute(String name, Object value) {
                if (name.equals("successMsg")) {
                    assertEquals("Doctor Logout Successfully.", value);
                }
            }
        });
        when(response.sendRedirect(anyString())).thenReturn(null);

        doctorLogoutServlet.doGet(request, response);

        verify(response).setAttribute("successMsg", "Doctor Logout Successfully.");
        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    public void testDoGet_DoctorLogoutFailed() throws ServletException, IOException {
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void removeAttribute(String name) {
            }

            @Override
            public Object getAttribute(String name) {
                return null;
            }

            @Override
            public void setAttribute(String name, Object value) {
            }
        });
        when(response.sendRedirect(anyString())).thenThrow(new IOException());

        assertThrows(IOException.class, () -> doctorLogoutServlet.doGet(request, response));
    }

    @Test
    public void testDoGet_NullRequest() throws ServletException, IOException {
        when(request.getSession()).thenReturn(null);

        assertThrows(NullPointerException.class, () -> doctorLogoutServlet.doGet(request, response));
    }

    @Test
    public void testDoGet_NullResponse() throws ServletException, IOException {
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void removeAttribute(String name) {
            }

            @Override
            public Object getAttribute(String name) {
                return new Doctor();
            }

            @Override
            public void setAttribute(String name, Object value) {
            }
        });

        assertThrows(NullPointerException.class, () -> doctorLogoutServlet.doGet(request, null));
    }
}