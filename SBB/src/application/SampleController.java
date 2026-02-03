package application;

import javafx.util.Duration;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.animation.TranslateTransition;

public class SampleController {
	@FXML
	private Label label;
	@FXML
	private TextField p1;
	@FXML
	private TextField p2;
	@FXML
	private TextField p3;
	@FXML
	private TextField p4;
	@FXML
    private Button exitButton;
	@FXML
    private Button backButton;
	@FXML
	private Button nextButton;
	@FXML
    private AnchorPane scenePane;
	@FXML
	private ImageView myImage;
	
	Stage stage;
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
	@FXML
    private void back(ActionEvent event)
    {
        try {
			
			Parent root = FXMLLoader.load(getClass().getResource("Home.fxml"));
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
	public void initialize() {
	     
	     TranslateTransition translate = new TranslateTransition();
	     translate.setNode(label);
	     translate.setFromX(-950);
	     translate.setToX(1500);
	     translate.setDuration(Duration.millis(7000));
	     translate.setCycleCount(TranslateTransition.INDEFINITE);
	     translate.play();
	     
	}
    public static String player1,player2,player3,player4;
    @FXML
	private void next(ActionEvent event)
	{
    	Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
	    MediaPlayer mediaPlayer = new MediaPlayer(music);
	    if(Main.key) mediaPlayer.play();
	   player1=p1.getText();
	   player2=p2.getText();
	   player3=p3.getText();
	   player4=p4.getText();
	   if(player1.length()==0 || player2.length()==0 || player3.length()==0 || player3.length()==0)
	   {
		    Alert alert=new Alert(AlertType.CONFIRMATION);
	    	alert.setTitle("Can not go to next page");
	    	alert.setHeaderText("You have not entered all players name.");
	    	alert.setContentText("Please fillup all the textfield.");
	    	if(alert.showAndWait().get()==ButtonType.OK)
	    	{
	    		stage=(Stage)scenePane.getScene().getWindow();
	    	}
	   }
	   else {
       try {
			Parent root = FXMLLoader.load(getClass().getResource("playground1.fxml"));
			Scene scene = new Scene(root);
			Stage primaryStage=(Stage)scenePane.getScene().getWindow();
			primaryStage.setScene(scene);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	   }
	}
	
   
}
