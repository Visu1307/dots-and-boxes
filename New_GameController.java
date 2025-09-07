package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class New_GameController {

	private Stage stage;
	private Scene scene;
	private Parent root;
	
	
	@FXML
	Label play1,play2; 
	
	@FXML
	TextField p1,p2;
	
	
	// Event Listener on Hyperlink.onMouseClicked
	@FXML
	public void Start_Game(MouseEvent event) throws IOException {
		
		String player1=p1.getText();
		String player2=p2.getText();
	
		FXMLLoader loader = new FXMLLoader(getClass().getResource("Game_Logic.fxml"));
		root=loader.load();

		Game_LogicController gameLogic = loader.getController();
		gameLogic.displayPlayerName(player1, player2);
		
		//root=FXMLLoader.load(getClass().getResource("Game_Logic.fxml"));
		stage=(Stage)((Node)event.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setMaximized(true);
		stage.show();
	}
}
