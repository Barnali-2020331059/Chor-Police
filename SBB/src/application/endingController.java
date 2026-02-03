package application;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;

public class endingController
{
	public Media music;
	public MediaPlayer mediaPlayer;
	@FXML
    private AnchorPane scenePane;
    public Stage stage;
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
    public  String[] names=playground1Controller.players;
    public int sc[]=playground1Controller.score;
    public int[] index=new int[4];
    @FXML
    private Label first;
    @FXML
    private Label second;
    @FXML
    private Label third;
    @FXML
    private Label fourth;
    @FXML
    private Label one;
    @FXML
    private Label two;
    @FXML
    private Label three;
    @FXML
    private Label four;
    @FXML
    private Label winnerlabel;
    @FXML
    private Label cglabel;
    @FXML
    private void play(ActionEvent event)
    {
         try {
			Main.initi();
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
    private void home(ActionEvent event)
    {
         try {
			Main.initi();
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
    public void initialize()
    {
    	FadeTransition fadeInOut = new FadeTransition(Duration.seconds(1),cglabel);
    	fadeInOut.setFromValue(0.3);
	    fadeInOut.setToValue(1.0);
	    fadeInOut.setAutoReverse(true);
    	fadeInOut.setCycleCount(FadeTransition.INDEFINITE);
	    fadeInOut.play();
	    
    	for(int k=0;k<4;k++) 
        {
        	index[k]=k;
        }
        for(int i=0;i<3;i++)
        {
        	for(int j=i+1;j<4;j++)
        	{
        		if(sc[i]<sc[j])
        		{
        			int temp=sc[i];
        			sc[i]=sc[j];
        			sc[j]=temp;
        			
        			temp=index[i];
        			index[i]=index[j];
        			index[j]=temp;
        		}
        	}
        }
        one.setText(names[index[0]]);
        two.setText(names[index[1]]);
        three.setText(names[index[2]]);
        four.setText(names[index[3]]);
        first.setText(Integer.toString(sc[0]));
        second.setText(Integer.toString(sc[1]));
        third.setText(Integer.toString(sc[2]));
        fourth.setText(Integer.toString(sc[3]));
        if(sc[0]==sc[1] && sc[0]==sc[2] && sc[0]==sc[3])
        {
        	winnerlabel.setText("ALL OF YOU");
        }
        else if(sc[0]==sc[1] && sc[0]==sc[2])
        {
        	winnerlabel.setText(names[index[0]]+",\n"+names[index[1]]+",\n"+names[index[2]]);
        }
        else if(sc[0]==sc[1])
        {
        	winnerlabel.setText(names[index[0]]+",\n"+names[index[1]]);
        }
        else
        {
        	winnerlabel.setText(names[index[0]]);
        }
    }

}