package org.example;

import gov.nasa.worldwind.geom.Position;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.services.PositionService;

import static javafx.application.Application.launch;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends Application {

    PositionService positionService = new PositionService();
    Stage primaryStage;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Position position = positionService.getISSPosition();

        primaryStage.setTitle("ISS Coordinates");

        Text text = new Text("Long" + position.getLongitude() + " " + " LAT " + position.getLatitude());

        StackPane root = new StackPane(text);

        primaryStage.setScene(new Scene(root,300,300));

        primaryStage.show();
    }
}