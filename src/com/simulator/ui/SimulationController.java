package com.simulator.ui;

import com.simulator.model.Client;
import com.simulator.model.Request;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class SimulationController {
    @FXML TextField ClientBox;
    @FXML ListView<Client> ClientList;
    @FXML ComboBox<Client> clientChoiceBox;

    ObservableList<Client> clients = FXCollections.observableArrayList();

    @FXML
    private void onClickAddBtn(){
        String name =  ClientBox.getText();
        Client client = new Client(name);
        clients.add(client);
    }

    @FXML
    public void initialize(){
            ClientList.setItems(clients);
            clientChoiceBox.setItems(clients);

    }


}
