package cz.szamel.kontrolaautobaterie;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private Label lblVnitrniOdporBaterie;

    @FXML
    private TextField txtNapetiMala;

    @FXML
    private TextField txtNapetiVelka;

    @FXML
    private TextField txtProudMala;

    @FXML
    private TextField txtProudVelka;

    @FXML
    void onBtnVypocti(ActionEvent event) {
        lblVnitrniOdporBaterie.setText("Zatím nic");
    }

}