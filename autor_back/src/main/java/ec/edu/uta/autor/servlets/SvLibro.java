package ec.edu.uta.autor.servlets;

import com.google.gson.Gson;
import ec.edu.uta.autor.daos.LibroDAO;
import ec.edu.uta.autor.models.Libro;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvLibro", urlPatterns = {"/SvLibro"})
public class SvLibro extends HttpServlet {

    private LibroDAO dao = new LibroDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            List<ec.edu.uta.autor.models.Libro> lista = dao.listar();
            out.print(gson.toJson(lista));
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        String contentType = request.getContentType();
        Libro l;
        if (contentType != null && contentType.contains("application/json")) {
            BufferedReader reader = request.getReader();
            l = gson.fromJson(reader, Libro.class);
        } else {
            l = new Libro(request.getParameter("id"), request.getParameter("titulo"), request.getParameter("id_autor"));
        }
        dao.agregar(l);
        response.setContentType("application/json");
        response.getWriter().print("{\"mensaje\":\"Libro agregado\"}");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        String id = request.getParameter("id");
        Libro l;
        if (id != null) {
            l = new Libro(id, request.getParameter("titulo"), request.getParameter("id_autor"));
        } else {
            BufferedReader reader = request.getReader();
            l = gson.fromJson(reader, Libro.class);
        }
        boolean ok = dao.actualizar(l);
        response.setContentType("application/json");
        response.getWriter().print("{\"actualizado\": " + ok + "}");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        String id = request.getParameter("id");
        boolean ok = dao.eliminar(id);
        response.setContentType("application/json");
        response.getWriter().print("{\"eliminado\": " + ok + "}");
    }

    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(HttpServletResponse.SC_OK);
    }
}
