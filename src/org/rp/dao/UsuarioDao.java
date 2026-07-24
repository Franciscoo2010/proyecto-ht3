
package org.rp.dao;

//Dato Acceso object, objeto de acceso a los datos

import org.rp.model.Usuario;
import java.sql.SQLException;
import java.sql.Connection;
import org.rp.util.Conexion;
import java.sql.ResultSet;
import java.sql.CallableStatement;



public class UsuarioDao {
    //Inicio de sesion
    public Usuario iniciarSesion(String usarname, String passwordHash){
      Usuario usuario = null;
      String sql = "{call sp_iniciar_sesion(?,?)}";
      
      //try
      //recursos: Connection, ResultSet
      
      
      try(Connection conexion = Conexion.getInstancia().conectar();
              CallableStatement consulta = conexion.prepareCall(sql)){
          
          consulta.setString(1, usarname);
          consulta.setString(2, passwordHash);
          {
         try(ResultSet tablaResultado = consulta.executeQuery()){
             if(tablaResultado.next()){
                 usuario = new Usuario();
                 usuario.setId(tablaResultado.getInt(1));
            usuario.setUsarname(tablaResultado.getString(2));     
                 usuario.setRol(tablaResultado.getString(3));

             
         }
         }
         
             
         }
      
                  
             } catch(SQLException e){
                 System.err.println("Error en iniciar seion:"+ e.getMessage());
             } 
       return usuario;
    }
    //Registrar usuario
    public boolean registarUsuario(String usarname, String paswordHash, String rol){
    
        
        return false;
    }
    
}
