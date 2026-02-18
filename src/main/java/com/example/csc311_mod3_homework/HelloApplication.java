package com.example.csc311_mod3_homework;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Load the FXML file that holds the design of the window
        FXMLLoader fxmlLoader =
                new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));

        // Create the scene using whatever is inside the FXML file
        Scene scene = new Scene(fxmlLoader.load());

        // Set the title that shows at the top of the window
        stage.setTitle("Loan Calculator");

        // Put the scene on the stage
        stage.setScene(scene);

        // Show the window to the user
        stage.show();
    }

    // This is the main method that starts the JavaFX program
    public static void main(String[] args) {
        launch();
    }
}