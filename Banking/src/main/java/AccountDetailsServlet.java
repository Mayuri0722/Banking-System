import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet("/AccountDetailsServlet")
public class AccountDetailsServlet extends HttpServlet {
   private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        String accno = (session != null) ? (String) session.getAttribute("accno") : null;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (accno != null) {
            out.println("<h2>Welcome Account No: " + accno + "</h2>");
            out.println("<a href='ViewBalanceServlet'>View Balance</a><br>");
            out.println("<a href='LogoutServlet'>Logout</a>");
        } else {
            response.sendRedirect("login.html");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
