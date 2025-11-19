package ec.edu.uta.autor.servlets;

import com.google.gson.Gson;
import ec.edu.uta.autor.daos.AutorDAO;
import ec.edu.uta.autor.models.Autor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvAutor", urlPatterns = {"/SvAutor"})
public class SvAutor extends HttpServlet {

    private AutorDAO dao = new AutorDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setContentType("application/json;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String id = request.getParameter("id");
            if (id != null && !id.trim().isEmpty()) {
                Autor a = dao.buscarPorId(id);
                if (a != null) {
                    List<Autor> lista = new ArrayList<>();
                    lista.add(a);
                    out.print(gson.toJson(lista));
                } else {
                    out.print("[]");
                }
            } else {
                List<Autor> lista = dao.listar();
                out.print(gson.toJson(lista));
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        String contentType = request.getContentType();
        Autor a;
        if (contentType != null && contentType.contains("application/json")) {
            BufferedReader reader = request.getReader();
            a = gson.fromJson(reader, Autor.class);
        } else {
            a = new Autor(request.getParameter("id"), request.getParameter("nombre"), request.getParameter("email"));
        }
        dao.agregar(a);
        response.setContentType("application/json");
        response.getWriter().print("{\"mensaje\":\"Autor agregado\"}");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        String id = request.getParameter("id");
        Autor a;
        if (id != null) {
            a = new Autor(id, request.getParameter("nombre"), request.getParameter("email"));
        } else {
            BufferedReader reader = request.getReader();
            a = gson.fromJson(reader, Autor.class);
        }
        boolean ok = dao.actualizar(a);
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
