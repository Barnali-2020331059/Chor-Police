package application;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class homeController {
	@FXML
    private Button playButton;
    @FXML
    private Button settingsButton;
    @FXML
    private Button exitButton;
    @FXML
    private AnchorPane scenePane;
    Stage stage;
    @FXML
    private void play(ActionEvent event)
    {
        try {
			
			Parent root = FXMLLoader.load(getClass().getResource("Sample.fxml"));
			Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
		    MediaPlayer mediaPlayer = new MediaPlayer(music);
		    if(Main.key) mediaPlayer.play();
			Scene scene = new Scene(root);
			Stage primaryStage=(Stage)scenePane.getScene().getWindow();
			primaryStage.setScene(scene);
			primaryStage.show();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
    @FXML
    private void settings(ActionEvent event)
    {
        try {
			
			Parent root = FXMLLoader.load(getClass().getResource("Settings.fxml"));
			Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
		    MediaPlayer mediaPlayer = new MediaPlayer(music);
		    if(Main.key) mediaPlayer.play();
			Scene scene = new Scene(root);
			Stage primaryStage=(Stage)scenePane.getScene().getWindow();
			primaryStage.setScene(scene);
			primaryStage.show();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
    @FXML
    private void exit(ActionEvent event)
    {
    	Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
	    MediaPlayer mediaPlayer = new MediaPlayer(music);
	    if(Main.key) mediaPlayer.play();
    	Alert alert=new Alert(AlertType.CONFIRMATION);
    	alert.setTitle("Exit");
    	alert.setHeaderText("The game is about to exit");
    	alert.setContentText("Are you sure want to exit?");
    	if(alert.showAndWait().get()==ButtonType.OK)
    	{
    		stage=(Stage)scenePane.getScene().getWindow();
    		stage.close();
    	}
    }
}
