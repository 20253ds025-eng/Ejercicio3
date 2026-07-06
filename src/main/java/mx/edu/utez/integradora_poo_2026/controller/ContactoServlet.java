package mx.edu.utez.integradora_poo_2026.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.integradora_poo_2026.model.Contacto;
import mx.edu.utez.integradora_poo_2026.model.dao.ContactoDao;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ContactoServlet", value = "/contacto")
public class ContactoServlet extends HttpServlet {

    private final ContactoDao contactoDao = new ContactoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Contacto> lista = contactoDao.getAll();
        request.setAttribute("listaContactos", lista);
        request.getRequestDispatcher("gestion-contactos.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String nombres = request.getParameter("nombres");
        String apellidos = request.getParameter("apellidos");
        String telefono = request.getParameter("telefono");
        String telefonoAlternativo = request.getParameter("telefonoAlternativo");
        String correo = request.getParameter("correo");
        String redSocial = request.getParameter("redSocial");

        Contacto nuevoContacto = new Contacto();
        nuevoContacto.setNombres(nombres);
        nuevoContacto.setApellidos(apellidos);
        nuevoContacto.setTelefono(telefono);
        nuevoContacto.setTelefonoAlternativo(telefonoAlternativo);
        nuevoContacto.setCorreo(correo);
        nuevoContacto.setRedSoscial(redSocial);

        contactoDao.create(nuevoContacto);

        response.sendRedirect("contacto");
    }
}
