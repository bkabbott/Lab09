import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import static java.lang.Double.parseDouble;

/**
 * File: Lab09Prob01.java
 * Class: CSCI 1302
 * Author: Brian Abbott, Jiya Shah, Myles McGee
 * Created on: 3/03/26
 * Last modified: 4/03/26
 * Description: A simple GUI program to calculate miles per gallon.
 */

public class Lab09Prob01 extends Application {

	public void start(Stage primaryStage) {
		//Create root and scene
		GridPane gridpane = new GridPane();
	    Scene scene = new Scene(gridpane, 200, 100);
	    
	    //Add text
		Text miles = new Text("Miles:");
	    gridpane.add(miles, 0, 0); 
		Text gallons = new Text("Gallons:");
	    gridpane.add(gallons, 0, 1); 
		Text mpg = new Text("MPG:");
	    gridpane.add(mpg, 0, 2); 
	    
	    //Add text fields
	    TextField mileInput = new TextField();
	    gridpane.add(mileInput, 1, 0);
	    TextField gallonInput = new TextField();
	    gridpane.add(gallonInput, 1, 1);
	    TextField mpgOutput = new TextField();
	    gridpane.add(mpgOutput, 1, 2);
	    
	    //Add buttons
	    Button reset = new Button("Reset");
	    gridpane.add(reset, 0, 3);
	    Button calc = new Button("Calculate");
	    gridpane.add(calc, 1, 3);

		// use lambda to calculate mpg after click event
		calc.setOnAction(e -> {
			double milesValue = parseDouble(mileInput.getText());
			double gallonsValue = parseDouble(gallonInput.getText());
			double milesPerGallon = milesValue / gallonsValue;
			mpgOutput.setText(String.valueOf(milesPerGallon));
		});

		reset.setOnAction(e -> {
			mileInput.setText(String.valueOf(0));
			gallonInput.setText(String.valueOf(0));
			mpgOutput.setText(String.valueOf(0));
		});
	    
	    //Set stage
	    primaryStage.setTitle("MPG Calculator");
	    primaryStage.setScene(scene);
	    primaryStage.show();
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
