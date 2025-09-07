package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class CreditsController {

	private Stage stage;
	private Scene scene;
	private Parent root;
	
	
	// Event Listener on Hyperlink.onMouseClicked
	@FXML
	public void Back_To_Main(MouseEvent event) throws IOException {
		root=FXMLLoader.load(getClass().getResource("First_Scene.fxml"));
		stage=(Stage)((Node)event.getSource()).getScene().getWindow();
		scene=new Scene(root);
		stage.setScene(scene);
		stage.setMaximized(true);
		stage.show();
	}
}
