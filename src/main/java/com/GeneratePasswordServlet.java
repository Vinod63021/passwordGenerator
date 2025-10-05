package com;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Random;

@WebServlet("/generatePassword")
public class GeneratePasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int length = Integer.parseInt(request.getParameter("length"));

        boolean includeUppercase = request.getParameter("includeUppercase") != null;
        boolean includeLowercase = request.getParameter("includeLowercase") != null;
        boolean includeNumbers = request.getParameter("includeNumbers") != null;
        boolean includeSymbols = request.getParameter("includeSymbols") != null;

        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String symbols = "!@#$%^&*()_-+=<>?/";

        String charPool = "";

        if (includeUppercase) charPool += uppercase;
        if (includeLowercase) charPool += lowercase;
        if (includeNumbers) charPool += numbers;
        if (includeSymbols) charPool += symbols;

        if (charPool.isEmpty()) {
            charPool = lowercase + numbers;
        }

        Random rand = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = rand.nextInt(charPool.length());
            password.append(charPool.charAt(index));
        }

        request.setAttribute("generatedPassword", password.toString());
        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}
