package controller;

//public class LoginServlet {
//}

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if(user.equals("admin") &&
                pass.equals("admin")){

            HttpSession session=req.getSession();

            session.setAttribute("user",user);

            resp.sendRedirect("dashboard.jsp");

        }else{

            resp.sendRedirect("login.jsp?error=1");

        }

    }

}