package murach.download;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import murach.business.Product;
import murach.data.ProductIO;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

@WebServlet("/download")
public class DownloadServlet extends HttpServlet {
    private static final int THREE_YEARS = 60 * 60 * 24 * 365 * 3;
    private ArrayList<Product> products;

    @Override
    public void init() throws ServletException {
        String path = getServletContext().getRealPath("/WEB-INF/products.txt");
        try {
            products = ProductIO.getProducts(path);
            getServletContext().setAttribute("products", products);
        } catch (IOException e) {
            throw new ServletException("Unable to load products", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("register".equals(action)) {
            Product product = ProductIO.getProduct(request.getParameter("productCode"), products);
            if (product == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            request.getSession().setAttribute("product", product);
            request.setAttribute("product", product);
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        } else if ("download".equals(action)) {
            request.setAttribute("product", request.getSession().getAttribute("product"));
            request.getRequestDispatcher("/downloads.jsp").forward(request, response);
        } else if ("viewCookies".equals(action)) {
            request.getRequestDispatcher("/view_cookies.jsp").forward(request, response);
        } else if ("deleteCookies".equals(action)) {
            deleteCookie(request, response, "userEmail");
            deleteCookie(request, response, "firstName");
            response.sendRedirect(request.getContextPath() + "/download");
        } else {
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding(StandardCharsets.UTF_8.name());
        Product product = (Product) request.getSession().getAttribute("product");
        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");

        if (product == null || email == null || email.trim().isEmpty()
                || firstName == null || firstName.trim().isEmpty()) {
            request.setAttribute("message", "Please enter your first name and email address.");
            request.setAttribute("product", product);
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        addCookie(response, "userEmail", email.trim());
        addCookie(response, "firstName", firstName.trim());
        response.sendRedirect(request.getContextPath() + "/download?action=download");
    }

    private void addCookie(HttpServletResponse response, String name, String value) {
        Cookie cookie = new Cookie(name, value);
        cookie.setMaxAge(THREE_YEARS);
        cookie.setPath(getServletContext().getContextPath().isEmpty()
                ? "/" : getServletContext().getContextPath());
        response.addCookie(cookie);
    }

    private void deleteCookie(HttpServletRequest request, HttpServletResponse response, String name) {
        Cookie cookie = new Cookie(name, "");
        cookie.setMaxAge(0);
        cookie.setPath(request.getContextPath().isEmpty() ? "/" : request.getContextPath());
        response.addCookie(cookie);
    }
}
