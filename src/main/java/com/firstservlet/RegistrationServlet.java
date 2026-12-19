package com.firstservlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/*
Create Function Module for User Registration System
*/
@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String user = request.getParameter("user");
        String pwd = request.getParameter("pwd");

        // Same rules as the login page
        if (user == null || !user.matches(LoginServlet.NAME_REGEX)) {
            show("Name must start with a capital and have at least 3 letters.", "/registration.html", request, response);
            return;
        }
        if (pwd == null || !pwd.matches(LoginServlet.PASSWORD_REGEX)) {
            show("Password needs 8+ characters, 1 upper case, 1 number and exactly 1 special character.",
                    "/registration.html", request, response);
            return;
        }
        if (!UserStore.register(user, pwd)) {
            show("This name is already registered.", "/registration.html", request, response);
            return;
        }

        show("Registration successful. Please login.", "/login.html", request, response);
    }

    // Prints the message, then shows the given page below it
    private void show(String message, String page, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().println("<p>" + message + "</p>");
        request.getRequestDispatcher(page).include(request, response);
    }
}
