package com.example.javafx_test;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class second_controller {

    @FXML
    Label nameLabel;

    public void displayName(String username)
    {
        nameLabel.setText("Hello " + username);
    }
}
