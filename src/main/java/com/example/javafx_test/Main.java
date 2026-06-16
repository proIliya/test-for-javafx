package com.example.javafx_test;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args)
    {
        launch(args);
    }

    @Override
    public void start(Stage Stage) throws Exception
    {
        //Group root = new Group();
        //Parent root = FXMLLoader.load(getClass().getResource("Main.fxml"));
        Parent root = FXMLLoader.load(Main.class.getResource("Main.fxml"));
        //Parent second = FXMLLoader.load(Main.class.getResource("second.fxml"));
        Scene scene = new Scene(root);
        //Scene scene = new Scene(root, 600, 600, Color.BLUE);
        // icon
        //Image icon = new Image();
        //Stage.getIcons().add(icon);
        //Stage.getIcons().add(new Image(Main.class.getResource("sonic.jpg")));
        // width and height
        /*Stage.setWidth(800);
        Stage.setHeight(600);
        Stage.setResizable(false);*/
        // set full screen
        /*Stage.setFullScreen(true);
        Stage.setFullScreenExitHint("you can't escape unless you press q.");
        Stage.setFullScreenExitKeyCombination(KeyCombination.keyCombination("q"));*/

        //****scene****
        // text
        /*Text text = new Text();
        text.setText("Helo world");
        text.setX(30);
        text.setY(45);
        text.setFont(Font.font("Arial", 50));
        text.setFill(Color.YELLOW);*/
        // line
        /*Line line = new Line();
        line.setStartX(200);
        line.setStartY(100);
        line.setEndX(400);
        line.setEndY(300);
        line.setStrokeWidth(5);
        line.setStroke(Color.RED);
        line.setOpacity(0.5);
        //line.setRotate(45);*/
        // rectangle
        /*Rectangle rectangle = new Rectangle();
        rectangle.setX(100);
        rectangle.setY(100);
        rectangle.setWidth(100);
        rectangle.setHeight(100);
        rectangle.setFill(Color.DARKRED);
        rectangle.setStrokeWidth(3);
        rectangle.setStroke(Color.BLACK);*/
        // triangle
        /*Polygon triangle = new Polygon();
        triangle.getPoints().setAll(
                200.0, 200.0,
                300.0, 300.0,
                200.0, 300.0);
        triangle.setFill(Color.YELLOW);*/
        // circle
        /*Circle circle = new Circle();
        circle.setCenterX(350);
        circle.setCenterY(350);
        circle.setRadius(50);
        circle.setFill(Color.ORANGE);*/

        //add image to scene
        //Image image = new Image("sonic.jpg");
        /*Image image = new Image(
                getClass().getResource("/images/sonic.jpg").toExternalForm()
        );*/


        //root.getChildren().add(text);
        //root.getChildren().add(rectangle);
        //root.getChildren().add(triangle);
        //root.getChildren().add(circle);
        //root.getChildren().add(line);
        //logout
        Stage.setOnCloseRequest(event ->{
            event.consume();
            logout(Stage);
        });
        //title
        Stage.setTitle("GUI TEST");

        Stage.setScene(scene);
        Stage.show();
    }
    //logout
    public void logout(Stage stage)
    {
        // logout allert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout");
        alert.setHeaderText("You are about to logout!");
        alert.setContentText("Are you sure you want to logout?");

        if(alert.showAndWait().get() == ButtonType.OK) {
            System.out.print("log out!");
            stage.close();
        }
    }
}
