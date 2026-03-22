package com.udb.rrhh.controllers;

import com.udb.rrhh.datos.EmpleadoDAO;
import com.udb.rrhh.modelo.Empleado;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "EmpleadoController", urlPatterns = {"/EmpleadoController"})
public class EmpleadoController extends HttpServlet {

    // Método solicitado en el punto 4 de la guía
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        EmpleadoDAO dao = new EmpleadoDAO();

        if (accion == null || accion.equals("listar")) {
            request.setAttribute("listaEmpleados", dao.listar());
            request.getRequestDispatcher("lista_empleados.jsp").forward(request, response);
        } 
        else if (accion.equals("guardar")) {
            Empleado e = new Empleado();
            e.setNombrePersona(request.getParameter("nombre"));
            e.setNumeroDui(request.getParameter("dui"));
            e.setCorreoInstitucional(request.getParameter("correo"));
            
            dao.insertar(e);
            response.sendRedirect("EmpleadoController?accion=listar");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }
}