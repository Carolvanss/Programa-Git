import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/registrarNino")
public class RegistrarNinoServlet extends HttpServlet {

    // GET -> muestra el formulario
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("registrarNino.jsp").forward(req, resp);
    }

    // POST -> recibe los datos del formulario y los guarda
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String nombre = req.getParameter("nombre");
        int edad = Integer.parseInt(req.getParameter("edad"));
        String grupo = req.getParameter("grupo");
        String acudiente = req.getParameter("acudiente");

        Nino nino = new Nino(nombre, edad, grupo, acudiente);
        new NinoDAO().insertarNino(nino);

        req.getRequestDispatcher("resultado.jsp").forward(req, resp);
    }
}