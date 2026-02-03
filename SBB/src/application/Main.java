package application;

import javafx.scene.Parent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;

public class Main extends Application {
	public static Media music;
	public static MediaPlayer mediaPlayer;
	public static int turn=5,sound=1,keypad=1;
	public static void initi()
	{
		int s[]= {0,0,0,0};
		String[] ss= {"","","",""};
		SampleController.player1=SampleController.player2=SampleController.player3=SampleController.player4="";
		playground1Controller.j=0;
		playground1Controller.i=0;
		playground1Controller.p=0;
		playground1Controller.players=ss;
		playground1Controller.score=s ;

	}
	public static boolean key=true;
	@Override
	public void start(Stage primaryStage) {
		try {
			
			Parent root = FXMLLoader.load(getClass().getResource("Home.fxml"));
			Scene scene = new Scene(root);
			 Image icon = new Image(getClass().getResourceAsStream("icon2.jpg"));
			 primaryStage.getIcons().add(icon);
			primaryStage.setScene(scene);
			
		    music = new Media(getClass().getResource("music1.mp3").toString());
		    mediaPlayer = new MediaPlayer(music);
		    mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
		    mediaPlayer.play();
			primaryStage.show();
			
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
