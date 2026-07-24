
package org.rp.system;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author informatica
 */
public class Main  extends Application{

    public static void main(String[] args) {
     launch(args); 
    }

    @Override
    public void start(Stage escenarioPrincipal) throws Exception {
        //covertir fxml en nodo rs¿aiz
        Parent raiz = FXMLLoader.load(getClass().getResource("/org/rp/view/InicioSesionView.fxml"));
        Scene escena = new Scene(raiz);
        
        escenarioPrincipal.setScene(escena);
        escenarioPrincipal.show();
        
    }
    
}
