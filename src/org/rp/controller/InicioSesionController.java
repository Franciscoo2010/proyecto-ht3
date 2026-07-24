
package org.rp.controller;

 
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import org.rp.dao.UsuarioDao;
import org.rp.model.Usuario;
import org.rp.util.SecurityUtil;
 
public class InicioSesionController implements Initializable {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
     private Button btnIniciarSesion;

    @FXML
    private Label lblMensaje;

    private UsuarioDao usuarioDAO;

    @Override

    public void initialize(URL url, ResourceBundle rb) {

        usuarioDAO = new UsuarioDao();

        lblMensaje.setText("");

        //btnIniciarSesion.setOnacction(e -> eventoInicioSesion());
    }

    @FXML

    public void eventoInicioSesion(ActionEvent evento) {

        String usuario = txtUsuario.getText();

        String password = txtPassword.getText();

        //verificación si los datos están vacios
        if (usuario.isEmpty() || password.isEmpty()) {

            lblMensaje.setStyle("-fx-background-color: #f8d7da; -fx-text-fill: #721c24; -fx-padding: 5px;");

            lblMensaje.setText("Por favor, complete todos los datos");

            return;

        }

        String passwordHash = SecurityUtil.hashSHA256(password);

        //llamar al dto para iniciar sesión
        Usuario usuarioIniciado = usuarioDAO.iniciarSesion(usuario, passwordHash);

        if (usuarioIniciado != null) {

            //lblMensaje.setStyle("-fx-background-color: #60682e; -fx-text-fill: #ffffff; -fx-padding: 5px;");
            lblMensaje.setText("Inicio correcto");

        } else {

            //lblMensaje.setStyle("-fx-background-color: #f8d7da; -fx-text-fill: #721c24; -fx-padding: 5px;");
            lblMensaje.setText("Usuario o contraseña incorrecta");

        }

    }

}
