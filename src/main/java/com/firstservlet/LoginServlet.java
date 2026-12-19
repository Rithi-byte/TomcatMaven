package com.firstservlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/*
Extend the Servlet to accept a valid Password
- Rule1: minimum 8 characters
- Rule2: should have at least 1 upper case
- Rule3: should have at least 1 numeric number in the password
- Rule4: has exactly 1 special character
*/
@WebServlet(
        description = "Login Servlet Testing",
        urlPatterns = {"/LoginServlet"},
        loadOnStartup = 1,      // run init() when Tomcat starts
        initParams = {
                @WebInitParam(name = "user", value = "Narayan"),
                @WebInitParam(name = "password", value = "BridgeLabz@1")
        }
)
public class LoginServlet extends HttpServlet {

    // One capital, then at least 2 more letters = minimum 3
    static final String NAME_REGEX = "^[A-Z][a-zA-Z]{2,}$";

    // Upper case, number, exactly 1 special character, minimum 8 characters
    static final String PASSWORD_REGEX =
            "^(?=.*[A-Z])(?=.*[0-9])(?=[a-zA-Z0-9]*[^a-zA-Z0-9\\s][a-zA-Z0-9]*$).{8,}$";

    // Adds the predefined user from @WebInitParam
    @Override
    public void init() {
        UserStore.register(getInitParameter("user"), getInitParameter("password"));
    }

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

        if (pwd == null || !pwd.matches(PASSWORD_REGEX)) {
            showError("Password needs 8+ characters, 1 upper case, 1 number and exactly 1 special character.",
                    request, response);
            return;
        }

        // Works for the predefined user and for registered users
        if (UserStore.isValid(user, pwd)) {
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
