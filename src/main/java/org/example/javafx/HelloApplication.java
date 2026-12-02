package org.example.javafx;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.*;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Button button1 = new Button("Click Me");
        button1.setOnAction(this::buttonClicked);

        Button button2 = new Button("Click Me too");
        button2.setOnAction(this::buttonClicked);

        Label label3 = new Label("Click these");

        HBox hbox = new HBox(20);
        hbox.getChildren().addAll( button1, button2);

        VBox vbox = new VBox(10);
        vbox.getChildren().addAll( label3, hbox);

        TextField textField = new TextField();
        textField.setPromptText("Type here");

        BorderPane borderPane = new BorderPane();
        borderPane.setTop(vbox);
        borderPane.setCenter(textField);

        Scene scene = new Scene(borderPane, 320, 240);

        stage.setTitle("JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public void buttonClicked(ActionEvent event)
    {
        System.out.println(event.getEventType());
        System.out.println("Button clicked!");
    }
}
