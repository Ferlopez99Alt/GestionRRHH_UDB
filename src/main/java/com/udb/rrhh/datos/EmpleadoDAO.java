package com.udb.rrhh.datos; // Ajusta a tu paquete

import com.udb.rrhh.modelo.Empleado; // Ajusta a tu modelo
import com.udb.rrhh.utilidades.Conexion; // Ajusta a tu clase conexión
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
    
    // Método para Listar (Criterio 6 de la rúbrica)
    public List<Empleado> listar() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM Empleados";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Empleado e = new Empleado();
                e.setIdEmpleado(rs.getInt("idEmpleado"));
                e.setNombrePersona(rs.getString("nombrePersona"));
                e.setNumeroDui(rs.getString("numeroDui"));
                e.setCorreoInstitucional(rs.getString("correoInstitucional"));
                lista.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    // Método para Insertar con PARAMETRIZACIÓN (Criterio 3 y 4)
    public boolean insertar(Empleado e) {
        String sql = "INSERT INTO Empleados (nombrePersona, numeroDui, correoInstitucional) VALUES (?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, e.getNombrePersona());
            ps.setString(2, e.getNumeroDui());
            ps.setString(3, e.getCorreoInstitucional());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}