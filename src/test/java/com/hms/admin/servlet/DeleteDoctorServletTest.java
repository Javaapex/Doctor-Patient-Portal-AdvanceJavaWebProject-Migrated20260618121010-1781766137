package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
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
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class DeleteDoctorServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO docDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DeleteDoctorServlet servlet;

    @BeforeEach
    public void setup() {
        when(req.getParameter("id")).thenReturn("1");
        when(req.getSession()).thenReturn(session);
        when(DBConnection.getConn()).thenReturn(dbConnection);
        when(docDAO.deleteDoctorById(anyInt())).thenReturn(true);
    }

    @Test
    public void testDoGet_DoctorDeleted() throws ServletException, IOException {
        servlet.doGet(req, resp);
        verify(session).setAttribute("successMsg", "Doctor Deleted Successfully.");
        verify(resp).sendRedirect("admin/view_doctor.jsp");
    }

    @Test
    public void testDoGet_DoctorNotDeleted() throws ServletException, IOException {
        when(docDAO.deleteDoctorById(anyInt())).thenReturn(false);
        servlet.doGet(req, resp);
        verify(session).setAttribute("errorMsg", "Something went wrong on server!");
        verify(resp).sendRedirect("admin/view_doctor.jsp");
    }

    @Test
    public void testDoGet_NullId() throws ServletException, IOException {
        when(req.getParameter("id")).thenReturn(null);
        assertThrows(NumberFormatException.class, () -> servlet.doGet(req, resp));
    }

    @Test
    public void testDoGet_EmptyId() throws ServletException, IOException {
        when(req.getParameter("id")).thenReturn("");
        assertThrows(NumberFormatException.class, () -> servlet.doGet(req, resp));
    }

    @Test
    public void testDoGet_NegativeId() throws ServletException, IOException {
        when(req.getParameter("id")).thenReturn("-1");
        assertThrows(NumberFormatException.class, () -> servlet.doGet(req, resp));
    }

    @Test
    public void testDoGet_BigId() throws ServletException, IOException {
        when(req.getParameter("id")).thenReturn("2147483648");
        assertThrows(NumberFormatException.class, () -> servlet.doGet(req, resp));
    }
}