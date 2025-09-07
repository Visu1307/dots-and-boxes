package application;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Game_LogicController {

	private Parent root;
	
	@FXML
	private AnchorPane container;
	
	@FXML
	Label player1,player2;
	
	public void displayPlayerName(String p1,String p2) {
		player1.setText(p1);
		player2.setText(p2);
	}
	
	Circle circle=new Circle(50, 50, 10, Color.BLACK);
	
	@FXML
	public void initialize() {
		Button btn=new Button("Hello");
		container.getChildren().add(btn);
	}
	

}
