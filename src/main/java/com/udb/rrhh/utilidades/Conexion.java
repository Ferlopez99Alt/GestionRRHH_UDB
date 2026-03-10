/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.udb.rrhh.utilidades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ferna
 */
public class Conexion {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=DB_RRHH_UDB;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "sa";
    private static final String PASS = "tu_password";
    
    public static Connection conectar(){
    Connection cn = null;
    try{
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        cn = DriverManager.getConnection(URL, USER, PASS);
    } catch (ClassNotFoundException | SQLException e) {
        System.out.println("Error de conexión: " + e.getMessage());
    }
        return cn;}
    
}
