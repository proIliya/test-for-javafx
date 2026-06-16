package com.example.javafx_test;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.IOException;

public class controller {

    /*@FXML
    private Circle circle;
    private double x;
    private double y;

    public void up(ActionEvent e)
    {
        //System.out.println("up");
        circle.setCenterY(y-=5);
    }
    public void down(ActionEvent e)
    {
        //System.out.println("down");
        circle.setCenterY(y+=5);
    }
    public void left(ActionEvent e)
    {
       // System.out.println("left");
        circle.setCenterX(x-=5);
    }
    public void right(ActionEvent e)
    {
        //System.out.println("right");
        circle.setCenterX(x+=5);
    }*/
    //switch scenes
    @FXML
    TextField nameTextField;

    private Stage stage;
    private Scene scene;
    private Parent root;

    /*public void switch_to_scene1(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(Main.class.getResource("Main.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void switch_to_scene2(ActionEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(Main.class.getResource("second.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }*/
    // login
    /*public void login(ActionEvent event) throws IOException {

        String username = nameTextField.getText();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("second.fxml"));
        root = loader.load();

        second_controller scene2controller = loader.getController();
        scene2controller.displayName(username);

        //root = FXMLLoader.load(getClass().getResource("second.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }*/
    // log out
    @FXML
    private Button logout_btn;
    @FXML
    private AnchorPane SCENEPANE;

    public void logout(ActionEvent event)
    {
        // logout allert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout");
        alert.setHeaderText("You are about to logout!");
        alert.setContentText("Are you sure you want to logout?");

        if(alert.showAndWait().get() == ButtonType.OK) {
            stage = (Stage) SCENEPANE.getScene().getWindow();
            System.out.print("log out!");
            stage.close();
        }
    }
}
