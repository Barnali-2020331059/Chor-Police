
package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class settingsController
{
	@FXML
    private AnchorPane scenePane;
	@FXML
	private RadioButton five,ten,fifteen,on,off,n,f;
	@FXML
	private void back()
	{
	try {
		if(f.isSelected()) 
		{
			Main.key=false;
			Main.keypad=0;
		}
		else 
		{
			Main.key=true;
			Main.keypad=1;
		}
		int turn=5;
		if(five.isSelected()) 
			{
			turn=5;
			Main.turn=5;
			}
		else if(ten.isSelected()) 
			{
			turn=10;
			Main.turn=10;
			}
		else 
			{
			turn=15;
			Main.turn=15;
			}
		playground1Controller.turn=turn;
		if(on.isSelected())
		{
			Main.mediaPlayer.play();
			Main.sound=1;
		}
		else 
			{
			Main.mediaPlayer.stop();
			Main.sound=0;
			}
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
	public void initialize()
	{
		if(Main.turn==5) five.setSelected(true);
		else if(Main.turn==10) ten.setSelected(true);
		else if(Main.turn==15) fifteen.setSelected(true);
		if(Main.sound==0) off.setSelected(true);
		else if(Main.sound==1) on.setSelected(true);
		if(Main.keypad==0) f.setSelected(true);
		else if(Main.keypad==1) n.setSelected(true);
	}
}