import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import static java.lang.Double.parseDouble;


/**
 * File: Lab09Prob02.java
 * Class: CSCI 1302
 * Author: Brian Abbott, Jiya Shah, Myles McGee
 * Created on: 4/03/26
 * Last modified: 4/03/26
 * Description: Simple Calculator GUI
 */

public class Lab09Prob02 extends Application {

    @Override
    public void start(Stage primaryStage) {
        // create text fields
        TextField operand1TextField = new TextField();
        TextField operand2TextField = new TextField();
        TextField answerTextField = new TextField();

        // create buttons
        Button additionButton = new Button("+");
        Button subtractionButton = new Button("-");
        Button multiplicationButton = new Button("*");
        Button divisionButton = new Button("/");

        // create gridpane and add buttons to it
        GridPane buttonsGridPane = new GridPane();
        buttonsGridPane.setAlignment(Pos.CENTER); // Set center alignment
        buttonsGridPane.add(additionButton, 0, 0);
        buttonsGridPane.add(subtractionButton, 1, 0);
        buttonsGridPane.add(multiplicationButton, 0, 1);
        buttonsGridPane.add(divisionButton,1, 1);

        // create a Hbox and add items to it
        HBox hbox = new HBox();
        hbox.getChildren().addAll(operand1TextField, buttonsGridPane, operand2TextField, answerTextField);

        // use lambda to add values after click event
        additionButton.setOnAction(e -> {
            double answer = calculateValue("+", parseDouble(operand1TextField.getText()), parseDouble(operand2TextField.getText()));
            answerTextField.setText(String.valueOf(answer));
        });

        // use lambda to subtract values after click event
        subtractionButton.setOnAction(e -> {
            double answer = calculateValue("-", parseDouble(operand1TextField.getText()), parseDouble(operand2TextField.getText()));
            answerTextField.setText(String.valueOf(answer));
        });

        // use lambda to multiply values after click event
        multiplicationButton.setOnAction(e -> {
            double answer = calculateValue("*", parseDouble(operand1TextField.getText()), parseDouble(operand2TextField.getText()));
            answerTextField.setText(String.valueOf(answer));
        });

        // use lambda to add values after click event
        divisionButton.setOnAction(e -> {
            double answer = calculateValue("/", parseDouble(operand1TextField.getText()), parseDouble(operand2TextField.getText()));
            answerTextField.setText(String.valueOf(answer));
        });


        // create scene and add it to the stage
        Scene scene = new Scene(hbox);
        primaryStage.setScene(scene);
        // render title
        primaryStage.setTitle("Simple Calculator");
        // show stage
        primaryStage.show();
    }

    private double calculateValue(String operator, double operand1, double operand2) {
        double answer;
        switch (operator) {
            case "+":
                answer = operand1 + operand2;
                break;
            case "-":
                answer = operand1 - operand2;
                break;
            case "*":
                answer = operand1 * operand2;
                break;
            case "/":
                answer = operand1 / operand2;
                break;
            default:
                answer = 0;
        }
        return answer;
    }

    public static void main(String[] args) {
        launch(args);
    }


}