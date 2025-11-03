import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/ViewBalanceServlet")
public class ViewBalanceServlet extends HttpServlet {
   private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        String accno = (session != null) ? (String) session.getAttribute("accno") : null;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (accno != null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mayuri", "root", "mayuri@#2006");

                PreparedStatement ps = con.prepareStatement("SELECT * FROM bank WHERE accno=?");
                ps.setString(1, accno);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    out.println("<h2>Account Details</h2>");
                    out.println("<table border='1'>");
                    out.println("<tr><th>Acc No</th><th>Name</th><th>Balance</th></tr>");
                    out.println("<tr><td>" + rs.getString("accno") + "</td><td>" +
              rs.getString("name") + "</td><td>" +
                                     rs.getDouble("balance") + "</td></tr>");
                    out.println("</table><br>");
                    out.println("<a href='AccountDetailsServlet'>Back</a><br>");
                    out.println("<a href='LogoutServlet'>Logout</a>"); 
                } else {
                    out.println("No details found.");
                }

                con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            response.sendRedirect("login.html");
        }
    }
}
