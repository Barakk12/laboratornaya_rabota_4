package com.example._4lab5variant.gui;

import com.example._4lab5variant.core.DataProcessor;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WindowApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label titleLabel = new Label("КОНВЕЙЕР ОБРАБОТКИ ДАННЫХ");
        titleLabel.setStyle("-fx-text-fill: linear-gradient(to right, #ff9900, #ff5500); -fx-font-weight: bold; -fx-font-size: 16px;");

        Label inputLabel = new Label("Входные строки (по одной на строку):");
        inputLabel.setStyle("-fx-text-fill: #ccbba1; -fx-font-weight: bold;");

        TextArea inputArea = new TextArea();
        inputArea.setPromptText("Введите числа, например:\n7\n2\n3\n2\n2");
        inputArea.setPrefHeight(150);
        inputArea.setStyle("-fx-control-inner-background: #241e1a; -fx-text-fill: #ff9900;");

        Button processButton = new Button("ОБРАБОТАТЬ ДАННЫЕ");
        processButton.setMaxWidth(Double.MAX_VALUE);
        processButton.setStyle("-fx-background-color: linear-gradient(to right, #ff9900, #ff5500); -fx-text-fill: #120e0b; -fx-font-weight: bold; -fx-padding: 10px; -fx-cursor: hand;");

        Label outputLabel = new Label("Повторяющиеся элементы (результат):");
        outputLabel.setStyle("-fx-text-fill: #ccbba1; -fx-font-weight: bold;");

        ListView<String> outputList = new ListView<>();
        outputList.setPrefHeight(150);
        outputList.setStyle("-fx-control-inner-background: #1a1512; -fx-text-fill: white;");

        processButton.setOnAction(e -> {
            String text = inputArea.getText();
            String[] lines = text.split("\n");
            String[] result = DataProcessor.processPipeline(lines);
            outputList.getItems().clear();
            outputList.getItems().addAll(result);
        });

        VBox mainLayout = new VBox(12);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setAlignment(Pos.CENTER_LEFT);
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom right, #1f1a16, #120e0b);");
        mainLayout.getChildren().addAll(titleLabel, inputLabel, inputArea, processButton, outputLabel, outputList);

        Scene scene = new Scene(mainLayout, 450, 480);
        primaryStage.setTitle("Конвейер Данных");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
