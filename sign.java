import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class LoginServlet extends HttpServlet {
    
    private Connection connection;
    
    @Override
    public void init() throws ServletException {
        try {
            // Initialize your database connection here
            String dbURL = "jdbc:mysql://localhost:3307/demo";
            String dbUsername = "root";
            String dbPassword = "";
            connection = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
        } catch (SQLException e) {
            throw new ServletException("Database connection error", e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Sanitize input (you can use a utility function or regex to sanitize the email and password)
        email = email.replaceAll("[^a-zA-Z0-9@.]", "");
        password = password.replaceAll("[^a-zA-Z0-9]", "");
        
        try {
            // Query the database for the admin record with the given email
            String query = "SELECT * FROM admin WHERE email=?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, email);
            ResultSet resultSet = stmt.executeQuery();
            
            if (resultSet.next()) {
                String storedPasswordHash = resultSet.getString("password");
                
                // Verify the password using a hash (assuming password is hashed)
                if (verifyPassword(password, storedPasswordHash)) {
                    // Set session attributes
                    HttpSession session = request.getSession();
                    session.setAttribute("email", email);
                    session.setAttribute("name", resultSet.getString("name"));
                    session.setAttribute("location", resultSet.getString("location"));
                    session.setAttribute("Aid", resultSet.getInt("Aid"));
                    
                    // Redirect to the admin page
                    response.sendRedirect("admin.jsp");
                } else {
                    // Password mismatch
                    request.setAttribute("error", "Password is incorrect.");
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                }
            } else {
                // Account does not exist
                request.setAttribute("error", "Account does not exist.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Database query error", e);
        }
    }
    
    private boolean verifyPassword(String enteredPassword, String storedHash) {
        // Assuming the password is hashed, we'll use a simple approach to compare
        // In a real-world application, you should use a proper password hashing method
        return storedHash.equals(hashPassword(enteredPassword));
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
    

    public void destroy() {
        try {
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
