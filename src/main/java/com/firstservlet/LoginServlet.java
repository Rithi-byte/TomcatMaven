package com.firstservlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/*
Extend the Servlet to accept a valid Name
- Name starts with Cap and has minimum 3 characters
*/
@WebServlet(
        description = "Login Servlet Testing",
        urlPatterns = {"/LoginServlet"},
        initParams = {
                @WebInitParam(name = "user", value = "Narayan"),
                @WebInitParam(name = "password", value = "BridgeLabz")
        }
)
public class LoginServlet extends HttpServlet {

    // One capital, then at least 2 more letters = minimum 3
    private static final String NAME_REGEX = "^[A-Z][a-zA-Z]{2,}$";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // "user" and "pwd" match the name values in login.html
        String user = request.getParameter("user");
        String pwd = request.getParameter("pwd");

        if (user == null || !user.matches(NAME_REGEX)) {
            showError("Name must start with a capital and have at least 3 letters.", request, response);
            return;      // stop here, don't check the login
        }

        // Predefined values from @WebInitParam
        String userID = getServletConfig().getInitParameter("user");
        String password = getServletConfig().getInitParameter("password");

        if (userID.equals(user) && password.equals(pwd)) {
            request.setAttribute("user", user);      // pass data to the JSP
            request.getRequestDispatcher("LoginSuccess.jsp").forward(request, response);
        } else {
            showError("Either user name or password is wrong.", request, response);
        }
    }

    // Prints the message, then shows the login form again below it
    private void showError(String message, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().println("<p style='color:red'>" + message + "</p>");
        request.getRequestDispatcher("/login.html").include(request, response);
    }
}
