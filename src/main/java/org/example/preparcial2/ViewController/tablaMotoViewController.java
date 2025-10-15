package org.example.preparcial2.ViewController;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.example.preparcial2.Model.Moto;
import org.example.preparcial2.Model.MotoAppFacade;
import org.example.preparcial2.Model.MotoInfoDecorator;

public class tablaMotoViewController {

    @FXML private TextField txtPlaca;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private ListView<String> listaMotos;

    private MotoAppFacade facade = new MotoAppFacade();

    @FXML
    public void registrarMoto() {
        try {
            String placa = txtPlaca.getText();
            String marca = txtMarca.getText();
            int modelo = Integer.parseInt(txtModelo.getText());

            facade.registrarMoto(placa, marca, modelo);

            Moto ultima = facade.obtenerMotos().get(facade.obtenerMotos().size() - 1);
            MotoInfoDecorator decorada = new MotoInfoDecorator(ultima);

            listaMotos.getItems().add(decorada.getDescripcion());

            txtPlaca.clear();
            txtMarca.clear();
            txtModelo.clear();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

