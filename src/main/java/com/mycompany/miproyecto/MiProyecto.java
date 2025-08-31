
package com.mycompany.miproyecto;

import com.mysql.cj.protocol.Resultset;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


public class MiProyecto {

    public static void main(String[] args) throws ClassNotFoundException {
        String url = "jdbc:mysql://localhost:3306/miproyecto";
        String username = "root";
        String password = "";
        
       
        
        try {            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            
            
       
        
        stmt.execute("""
                     CREATE TABLE IF NOT EXISTS usuarios
                     (id INT AUTO_INCREMENT PRIMARY KEY,
                     nombre VARCHAR(50));""" );
        
        
        
         stmt.execute("INSERT INTO `usuarios` (`id`, `nombre`) VALUES (NULL, 'oscar');");
        System.out.println("usuario insertado en la base de datos");
                      
        obtenerUsuarios(stmt);               
                
         
        stmt.executeUpdate("UPDATE `usuarios` SET `nombre` = 'juan'");
                System.out.println("Usuario actualizado");
                
                
            
        obtenerUsuarios(stmt);
                
                stmt.execute("DELETE FROM usuarios WHERE nombre = 'juan';");
                System.out.println("Usuario eliminado");
                
               
            
        obtenerUsuarios(stmt);
                
        } catch (SQLException ex) {
            Logger.getLogger(MiProyecto.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        
         
           
    }
    
      private static void obtenerUsuarios(Statement stmt)  throws SQLException {
                ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios");
        
        
           while(rs.next()){
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                System.out.println("Id: " +id+ " Nombre: " + nombre);
            }
      }
}
