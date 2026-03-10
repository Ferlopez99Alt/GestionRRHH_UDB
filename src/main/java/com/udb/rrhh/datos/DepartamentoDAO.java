/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.udb.rrhh.datos;

import com.udb.rrhh.modelo.Departamento;
import com.udb.rrhh.utilidades.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ferna
 */
public class DepartamentoDAO {
    public boolean insertar(Departamento depto) {
        String sql = "INSERT INTO Departamento (nombreDepartamento, descripcionDepartamento) VALUES (?, ?)";
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, depto.getNombreDepartamento());
            ps.setString(2, depto.getDescripcionDepartamento());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}
