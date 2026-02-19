package com.example.util;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServlet;

public class LeaveApplicationForm extends HttpServlet {
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public LeaveApplicationForm() {
        super();
    }

    protected void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp)
            throws javax.servlet.ServletException, java.io.IOException {
        String path = req.getServletPath();

        if ("/login".equals(path)) {
            String username = req.getParameter("username");
            String password = req.getParameter("password");

            if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
                resp.sendRedirect(req.getContextPath() + "/home/services.jsp");
                return;
            }

            req.setAttribute("error", "Invalid username or password.");
            RequestDispatcher dispatcher = req.getRequestDispatcher("/index.jsp");
            dispatcher.forward(req, resp);
            return;
        }

        if ("/submitLeave".equals(path)) {
            resp.sendRedirect(req.getContextPath() + "/success.jsp");
            return;
        }

        resp.sendError(javax.servlet.http.HttpServletResponse.SC_NOT_FOUND);
    }

    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp)
            throws javax.servlet.ServletException, java.io.IOException {
        String path = req.getServletPath();

        if ("/login".equals(path) || "/".equals(path)) {
            RequestDispatcher dispatcher = req.getRequestDispatcher("/index.jsp");
            dispatcher.forward(req, resp);
            return;
        }

        resp.sendError(javax.servlet.http.HttpServletResponse.SC_NOT_FOUND);
    }
}
