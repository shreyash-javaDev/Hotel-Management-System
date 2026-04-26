// package main;

// import dao.DBUtil;
// import jakarta.servlet.ServletException;
// import jakarta.servlet.annotation.WebServlet;
// import jakarta.servlet.http.HttpServlet;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;

// import java.io.IOException;
// import java.io.PrintWriter;
// import java.sql.Connection;
// import java.sql.PreparedStatement;
// import java.sql.ResultSet;

// @WebServlet("/login")
// public class LoginServlet extends HttpServlet {

//     @Override
//     protected void doPost(HttpServletRequest req, HttpServletResponse res)
//             throws ServletException, IOException {

//         String username = req.getParameter("username");
//         String password = req.getParameter("password");

//         res.setContentType("text/html");
//         PrintWriter out = res.getWriter();

//         try (Connection con = DBUtil.getConnection()) {

//             String sql = "SELECT * FROM users WHERE username=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, username);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (rs.next()) {
//                 out.println("<h2 style='color:green'>Login Successful ✅</h2>");
//             } else {
//                 out.println("<h2 style='color:red'>User not found ❌ Please register yourself</h2>");
//             }

//         } catch (Exception e) {
//             e.printStackTrace();
//             out.println("<h3>Error occurred</h3>");
//         }
//     }
// }
