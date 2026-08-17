package experiment1;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AdditionServlet")
public class AdditionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int a = 10;
        int b = 20;

        int sum = a + b;

        response.setContentType("text/html");

        response.getWriter().println("<html><body>");
        response.getWriter().println("<h1>Experiment 1: Addition of Two Numbers</h1>");
        response.getWriter().println("<h2>First Number = " + a + "</h2>");
        response.getWriter().println("<h2>Second Number = " + b + "</h2>");
        response.getWriter().println("<h2>Addition = " + sum + "</h2>");
        response.getWriter().println("</body></html>");
    }
}