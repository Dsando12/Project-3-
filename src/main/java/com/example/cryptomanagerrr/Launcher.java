/*
 * Class: CMSC203
 * Instructor: GARY THAI
 * Description: The JavaFX beginning and opens the window.
 * Due: 10/20/2025
 * Platform/compile: IntelliJ IDEA CE
 * I pledge that I have completed the programming  assignment independently.
 *  I have not copied the code from a student or any source.
 *  I have not given my code to any student.
 *  Print your Name here: David Sandoval
 */
package com.example.cryptomanagerrr;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Launcher extends Application {

    @Override
    public void start(Stage primaryStage) {
        FXMainPane root = new FXMainPane();
        Scene scene = new Scene(root, 700, 500);
        primaryStage.setTitle("Crypto Manager");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
