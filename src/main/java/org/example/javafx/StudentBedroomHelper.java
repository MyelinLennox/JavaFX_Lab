package org.example.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class StudentBedroomHelper extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        BorderPane pane = new BorderPane();

        TextField studentName = new TextField();

        ComboBox<String> bedroom = new ComboBox<>();
        bedroom.getItems().addAll("Room 1", "Room 2", "Room 3", "Room 4", "Room 5");

        DatePicker startDate = new DatePicker(); // Javafx has a built in DatePicekr widget apparently
        DatePicker endDate = new DatePicker();

        VBox start = new VBox();
        start.getChildren().addAll(new Label("Start"), startDate);

        VBox end = new VBox();
        end.getChildren().addAll(new Label("End"), endDate);

        HBox dates = new HBox();
        dates.getChildren().addAll(start, end);

        Button assignButton = new Button("Assign");
        Label result = new Label();

        VBox form = new VBox();
        form.getChildren().addAll(
                new Label("Name"),
                studentName,
                new Label("Bedroom"),
                bedroom,
                dates,
                assignButton
        );

        pane.setCenter(form);
        pane.setBottom(result);

        Scene scene = new Scene(pane, 500, 300);
        stage.setTitle("Bedroom Assignment Helper");
        stage.setScene(scene);
        stage.show();
    }
}