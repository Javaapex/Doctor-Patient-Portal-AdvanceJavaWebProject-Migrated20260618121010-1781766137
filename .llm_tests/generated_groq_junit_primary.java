package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.User;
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
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminLoginServlet adminLoginServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("admin");
    }

    @Test
    public void testAdminLoginValidCredentials() throws ServletException, IOException {
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void setAttribute(String name, Object value) {
                // do nothing
            }

            @Override
            public Object getAttribute(String name) {
                return null;
            }

            @Override
            public void removeAttribute(String name) {
                // do nothing
            }

            @Override
            public Object getAttributeNames() {
                return null;
            }

            @Override
            public long getCreationTime() {
                return 0;
            }

            @Override
            public String getId() {
                return null;
            }

            @Override
            public long getLastAccessedTime() {
                return 0;
            }

            @Override
            public int getMaxInactiveInterval() {
                return 0;
            }

            @Override
            public HttpSessionContext getSessionContext() {
                return null;
            }

            @Override
            public Object getValue(String name) {
                return null;
            }

            @Override
            public Enumeration<String> getValues(String name) {
                return null;
            }

            @Override
            public void putValue(String name, Object value) {
                // do nothing
            }

            @Override
            public void removeValue(String name) {
                // do nothing
            }
        });

        adminLoginServlet.doPost(request, response);

        verify(response).sendRedirect("admin/index.jsp");
        verify(request.getSession()).setAttribute("adminObj", new User());
    }

    @Test
    public void testAdminLoginInvalidCredentials() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn("invalid@gmail.com");
        when(request.getParameter("password")).thenReturn("invalid");

        adminLoginServlet.doPost(request, response);

        verify(response).sendRedirect("admin_login.jsp");
        verify(request.getSession()).setAttribute("errorMsg", "Invalid Username or Password.");
    }

    @Test
    public void testAdminLoginNullEmail() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn(null);
        when(request.getParameter("password")).thenReturn("admin");

        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testAdminLoginNullPassword() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn(null);

        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }
}