package experiment2;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ArithmeticServlet")
public class ArithmeticServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String num1 = request.getParameter("num1");
        String num2 = request.getParameter("num2");
        String operation = request.getParameter("operation");

        if (num1 == null || num2 == null || operation == null) {

            response.getWriter().println("<html><body>");

            response.getWriter().println("<h2>Arithmetic Operations</h2>");

            response.getWriter().println("<form action='ArithmeticServlet' method='get'>");

            response.getWriter().println("Enter First Number: ");
            response.getWriter().println("<input type='number' name='num1'><br><br>");

            response.getWriter().println("Enter Second Number: ");
            response.getWriter().println("<input type='number' name='num2'><br><br>");

            response.getWriter().println("Select Operation: ");
            response.getWriter().println("<select name='operation'>");
            response.getWriter().println("<option value='add'>Addition</option>");
            response.getWriter().println("<option value='sub'>Subtraction</option>");
            response.getWriter().println("<option value='mul'>Multiplication</option>");
            response.getWriter().println("<option value='div'>Division</option>");
            response.getWriter().println("</select><br><br>");

            response.getWriter().println("<input type='submit' value='Calculate'>");

            response.getWriter().println("</form>");

            response.getWriter().println("</body></html>");

            return;
        }

        double a = Double.parseDouble(num1);
        double b = Double.parseDouble(num2);

        double result = 0;

        if (operation.equals("add")) {
            result = a + b;
        } 
        else if (operation.equals("sub")) {
            result = a - b;
        } 
        else if (operation.equals("mul")) {
            result = a * b;
        } 
        else if (operation.equals("div")) {

            if (b == 0) {
                response.getWriter().println("Cannot divide by zero.");
                return;
            }

            result = a / b;
        }

        response.getWriter().println("<html><body>");

        response.getWriter().println("<h2>Arithmetic Result</h2>");

        response.getWriter().println("<p>First Number: " + a + "</p>");
        response.getWriter().println("<p>Second Number: " + b + "</p>");
        response.getWriter().println("<p>Result: " + result + "</p>");

        response.getWriter().println("<br><a href='ArithmeticServlet'>Go Back</a>");

        response.getWriter().println("</body></html>");
    }
}