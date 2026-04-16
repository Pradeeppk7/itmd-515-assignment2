package io.github.pradeeppk7.hrds.web;

import io.github.pradeeppk7.hrds.dao.DepartmentDao;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/departments")
public class DepartmentsServlet extends HttpServlet {

    @Resource(lookup = "jdbc/HrDS")
    private DataSource dataSource;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            DepartmentDao dao = new DepartmentDao(dataSource);
            req.setAttribute("departments", dao.findAll());
            req.getRequestDispatcher("/WEB-INF/views/departments.jsp").forward(req, resp);
        } catch (Exception ex) {
            throw new ServletException("Failed to load departments.", ex);
        }
    }
}