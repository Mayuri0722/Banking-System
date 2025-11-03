import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accno = request.getParameter("acno").trim();
        HttpSession session = request.getSession();
        session.setAttribute("accno", accno);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mayuri", "root", "mayuri@#2006");

            PreparedStatement ps = con.prepareStatement("SELECT * FROM bank WHERE accno=?");
            ps.setString(1, accno);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                response.sendRedirect("AccountDetailsServlet");
            } else {
                response.sendRedirect("login.html");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
