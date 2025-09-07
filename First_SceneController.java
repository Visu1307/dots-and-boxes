package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
public class First_SceneController {
	
	private Stage stage;
	private Scene scene;
	private Parent root;
	
	// Event Listener on Hyperlink.onMouseClicked
	@FXML
	public void Close_App(MouseEvent event) {
		javafx.application.Platform.exit();
	}
	
	@FXML
	public void Switch_To_Credits(ActionEvent event) throws IOException {
		root=FXMLLoader.load(getClass().getResource("Credits.fxml"));
		stage=(Stage)((Node)event.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setIconified(false);
		stage.show();
	}
	
	public void Switch_To_Help(MouseEvent event) throws IOException {
		root=FXMLLoader.load(getClass().getResource("Help.fxml"));
		stage=(Stage)((Node)event.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setMaximized(true);
		stage.show();
	}
	
	public void New_Game(MouseEvent event) throws IOException {
		root=FXMLLoader.load(getClass().getResource("New_Game.fxml"));
		stage=(Stage)((Node)event.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setMaximized(true);
		stage.show();
	}
}
