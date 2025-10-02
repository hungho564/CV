package com.example.cv;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "HomeServlet", urlPatterns = {"/cv"})
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Simple attributes (no JSTL used in JSP; EL is fine but optional)
        request.setAttribute("fullName", "Hồ Xuân Hưng");
        request.setAttribute("title", "Thực Tập Java");
        request.setAttribute("phone", "0935416414");
        request.setAttribute("email", "hoxuanhung0506@gmail.com");
        request.setAttribute("address", "Lê Ngọc Hân, Tây Lộc, Huế");
        request.setAttribute("dob", "05/06/2004");

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
