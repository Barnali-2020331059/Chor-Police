
package application;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

import java.util.Random;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.animation.FadeTransition;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class playground1Controller {
	public static int turn=5;
	public static int gap=10;
	public boolean flag=true;
	public int police=0,chor=1,dakat=2,daroga=3;
	public String s[]= {"POLICE","CHOR","DAKAT","DAROGA"};
	public String s1[]= {"500","0","900","1200"};
	@FXML
	private Button startButton;
	@FXML
	private Button exitButton;
	@FXML
	private Label myLabel;
	@FXML
	public Button myButton1;
	@FXML
	public Button myButton2;
	@FXML
	public Button myButton3;
	@FXML
	public Button myButton4;
	public int randomInt1;
	@FXML
	private Label player1;
	@FXML
	private Label player2;
	@FXML
	private Label player3;
	@FXML
	private Label player4;
	@FXML
	private Label sc1;
	@FXML
	private Label sc2;
	@FXML
	private Label sc3;
	@FXML
	private Label sc4;
	@FXML
	private Button nextButton;
	@FXML
    private AnchorPane scenePane;
	@FXML
	private Label turnLabel;
	public static int j=0;
	public static int c;
	
    public String pl1=SampleController.player1;
    public String pl2=SampleController.player2;
    public String pl3=SampleController.player3;
    public String pl4=SampleController.player4;
    public static String players[]=new String[4];
    public int kunplayerkuntaselectkorse[]=new int[4];
    public int kunbuttonekunplayer[]=new int[4];
    public int inbutton[]=new int[4];
    public static int i=0;
    public static int[] score=new int[4];
    static int p;
    
    public int per[][]= { {0 ,1 ,2, 3} , {0, 2, 1, 3} , {0, 3, 1, 2} ,{0,1,3,2},
    		{0,2,3,1},{0,3,2,1},{1,0,2,3},{1,0,3,2},{1,2,0,3},{1,2,3,0},
    		{1,3,0,2},{1,3,2,0},{2,0,1,3},{2,0,3,1},{2,1,0,3},{2,1,3,0},
    		{2,3,0,1},{2,3,1,0},{3,0,1,2},{3,0,2,1},{3,1,0,2},{3,1,2,0},{3,2,0,1},{3,2,1,0} };
    
    public void mb()
    {
    	myButton1.setText("?");
		myButton2.setText("?");
		myButton3.setText("?");
		myButton4.setText("?");
    }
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
    @FXML
    private void next(ActionEvent event)
    {
    	try {
			
			Parent root = FXMLLoader.load(getClass().getResource("ending.fxml"));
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
    private void button1(){
    	Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
	    MediaPlayer mediaPlayer = new MediaPlayer(music);
	    if(Main.key) mediaPlayer.play();

    	if(j>turn || flag==false) return;
    	if(i>=4)
    	{
    		if(inbutton[0]!=1)
    		{
    			myLabel.setText(":( THIEF is not here!!!");
    			score[kunbuttonekunplayer[c]]+=500;
    			score[p]+=0;
    			s1[0]="0";
    			s1[1]="500";
    			
    		}
    		else
    		{
    			myLabel.setText(":3..Hehe...THIEF is caught!!!");
    			score[kunbuttonekunplayer[c]]+=0;
    			score[p]+=500;
    		}

    		sc1.setText(Integer.toString(score[0]));
    		sc2.setText(Integer.toString(score[1]));
    		sc3.setText(Integer.toString(score[2]));
    		sc4.setText(Integer.toString(score[3]));
    		myButton1.setVisible(true);
    		myButton2.setVisible(true);
    		myButton3.setVisible(true);
    		myButton4.setVisible(true);
    		myButton1.setText(players[kunbuttonekunplayer[0]]+"\n"+s[inbutton[0]]+"!\n"+s1[inbutton[0]]);
    		myButton2.setText(players[kunbuttonekunplayer[1]]+"\n"+s[inbutton[1]]+"!\n"+s1[inbutton[1]]);
    		myButton3.setText(players[kunbuttonekunplayer[2]]+"\n"+s[inbutton[2]]+"!\n"+s1[inbutton[2]]);
    		myButton4.setText(players[kunbuttonekunplayer[3]]+"\n"+s[inbutton[3]]+"!\n"+s1[inbutton[3]]);
    		s1[0]="500";
			s1[1]="0";
    		flag=false;
    		PauseTransition pause = new PauseTransition(Duration.seconds(gap));
    		pause.setOnFinished(event -> {if(j<turn) 
    		{
    			myLabel.setVisible(false);
    			startButton.setText("Click here for next turn");
    			startButton.setVisible(true);
    			myButton1.setVisible(false);
        		myButton2.setVisible(false);
        		myButton3.setVisible(false);
        		myButton4.setVisible(false);
        		flag=true;
    		}
    		else
    		{
    			myLabel.setVisible(false);
    			nextButton.setVisible(true);
    			turnLabel.setVisible(false);
    			myButton1.setVisible(false);
        		myButton2.setVisible(false);
        		myButton3.setVisible(false);
        		myButton4.setVisible(false);
        		flag=true;
    		}
    		});
    		pause.play();
    		return;
    	}
    	myButton1.setVisible(false);
    	kunplayerkuntaselectkorse[per[randomInt1][i]]=0;
	    kunbuttonekunplayer[0]=per[randomInt1][i];
	    if(inbutton[0]==2) score[per[randomInt1][i]]+=900;
	    else if(inbutton[0]==3) score[per[randomInt1][i]]+=1200;
	    i++;
	    if(i>=4)
	    {
	    	if(inbutton[0]==0)
	    	{
	    		myButton2.setVisible(true);
	    		myButton3.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[0]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[0];
	    	}
	    	else if(inbutton[1]==0)
	    	{
	    		myButton1.setVisible(true);
	    		myButton3.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[1]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[1];
	    	}
	    	else if(inbutton[2]==0)
	    	{
	    		myButton1.setVisible(true);
	    		myButton2.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[2]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[2];
	    	}
	    	else
	    	{
	    		myButton1.setVisible(true);
	    		myButton2.setVisible(true);
	    		myButton3.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[3]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[3];
	    	}
	    }
	    else
	    {
	    	myLabel.setText(players[per[randomInt1][i]]+ " ! select a box..");
	    	myLabel.setVisible(true);
	    }
    	
    }
    @FXML
    public void button2() {
    	Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
	    MediaPlayer mediaPlayer = new MediaPlayer(music);
	    if(Main.key) mediaPlayer.play();

    	if(j>turn|| flag==false) return;
    	if(i>=4)
    	{
    		if(inbutton[1]!=1)
    		{
    			myLabel.setText(":( THIEF is not here!!!");
    			score[kunbuttonekunplayer[c]]+=500;
    			score[p]+=0;
    			s1[0]="0";
    			s1[1]="500";
    			
    		}
    		else
    		{
    			myLabel.setText(":3..Hehe...THIEF is caught!!!");
    			score[kunbuttonekunplayer[c]]+=0;
    			score[p]+=500;
    		}
    		sc1.setText(Integer.toString(score[0]));
    		sc2.setText(Integer.toString(score[1]));
    		sc3.setText(Integer.toString(score[2]));
    		sc4.setText(Integer.toString(score[3]));
    		myButton1.setVisible(true);
    		myButton2.setVisible(true);
    		myButton3.setVisible(true);
    		myButton4.setVisible(true);
    		myButton1.setText(players[kunbuttonekunplayer[0]]+"\n"+s[inbutton[0]]+"!\n"+s1[inbutton[0]]);
    		myButton2.setText(players[kunbuttonekunplayer[1]]+"\n"+s[inbutton[1]]+"!\n"+s1[inbutton[1]]);
    		myButton3.setText(players[kunbuttonekunplayer[2]]+"\n"+s[inbutton[2]]+"!\n"+s1[inbutton[2]]);
    		myButton4.setText(players[kunbuttonekunplayer[3]]+"\n"+s[inbutton[3]]+"!\n"+s1[inbutton[3]]);
    		flag=false;
    		s1[0]="500";
			s1[1]="0";
    		PauseTransition pause = new PauseTransition(Duration.seconds(gap));
    		pause.setOnFinished(event -> {if(j<turn) 
    		{
    			myLabel.setVisible(false);
    			startButton.setText("Click here for next turn");
    			startButton.setVisible(true);	
    			myButton1.setVisible(false);
        		myButton2.setVisible(false);
        		myButton3.setVisible(false);
        		myButton4.setVisible(false);
        		flag=true;
    		}
    		else
    		{
    			myLabel.setVisible(false);
    			nextButton.setVisible(true);
    			turnLabel.setVisible(false);
    			myButton1.setVisible(false);
        		myButton2.setVisible(false);
        		myButton3.setVisible(false);
        		myButton4.setVisible(false);
        		flag=true;
    		}
    		});
    		pause.play();
    		return;
    	}
    	myButton2.setVisible(false);
    	kunplayerkuntaselectkorse[per[randomInt1][i]]=1;
	    kunbuttonekunplayer[1]=per[randomInt1][i];
	    if(inbutton[1]==2) score[per[randomInt1][i]]+=900;
	    else if(inbutton[1]==3) score[per[randomInt1][i]]+=1200;
	    i++;
	    if(i>=4)
	    {
	    	if(inbutton[0]==0)
	    	{
	    		myButton2.setVisible(true);
	    		myButton3.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[0]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[0];
	    	}
	    	else if(inbutton[1]==0)
	    	{
	    		myButton1.setVisible(true);
	    		myButton3.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[1]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[1];
	    	}
	    	else if(inbutton[2]==0)
	    	{
	    		myButton1.setVisible(true);
	    		myButton2.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[2]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[2];
	    	}
	    	else
	    	{
	    		myButton1.setVisible(true);
	    		myButton2.setVisible(true);
	    		myButton3.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[3]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[3];
	    	}
	    }
	    else
	    {
	    	myLabel.setText(players[per[randomInt1][i]]+ " ! select a box..");
	    	myLabel.setVisible(true);
	    }
    }
    @FXML
    public void button3() {
    	Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
	    MediaPlayer mediaPlayer = new MediaPlayer(music);
	    if(Main.key) mediaPlayer.play();

    	if(j>turn|| flag==false) return;
    	if(i>=4)
    	{
    		if(inbutton[2]!=1)
    		{
    			myLabel.setText(":( THIEF is not here!!!");
    			score[kunbuttonekunplayer[c]]+=500;
    			score[p]+=0;
    			s1[0]="0";
    			s1[1]="500";
    		}
    		else
    		{
    			myLabel.setText(":3..Hehe...THIEF is caught!!!");
    			score[kunbuttonekunplayer[c]]+=0;
    			score[p]+=500;
    		}
    	

    		sc1.setText(Integer.toString(score[0]));
    		sc2.setText(Integer.toString(score[1]));
    		sc3.setText(Integer.toString(score[2]));
    		sc4.setText(Integer.toString(score[3]));
    		myButton1.setVisible(true);
    		myButton2.setVisible(true);
    		myButton3.setVisible(true);
    		myButton4.setVisible(true);
    		myButton1.setText(players[kunbuttonekunplayer[0]]+"\n"+s[inbutton[0]]+"!\n"+s1[inbutton[0]]);
    		myButton2.setText(players[kunbuttonekunplayer[1]]+"\n"+s[inbutton[1]]+"!\n"+s1[inbutton[1]]);
    		myButton3.setText(players[kunbuttonekunplayer[2]]+"\n"+s[inbutton[2]]+"!\n"+s1[inbutton[2]]);
    		myButton4.setText(players[kunbuttonekunplayer[3]]+"\n"+s[inbutton[3]]+"!\n"+s1[inbutton[3]]);
    		flag=false;
    		s1[0]="500";
			s1[1]="0";
    		PauseTransition pause = new PauseTransition(Duration.seconds(gap));
    		pause.setOnFinished(event -> {if(j<turn) 
    		{
    			myLabel.setVisible(false);
    			startButton.setText("Click here for next turn");
    			startButton.setVisible(true);
    			myButton1.setVisible(false);
        		myButton2.setVisible(false);
        		myButton3.setVisible(false);
        		myButton4.setVisible(false);
        		flag=true;
    		}
    		else
    		{
    			myLabel.setVisible(false);
    			nextButton.setVisible(true);
    			turnLabel.setVisible(false);
    			myButton1.setVisible(false);
        		myButton2.setVisible(false);
        		myButton3.setVisible(false);
        		myButton4.setVisible(false);
        		flag=true;
    		}
    		});
    		pause.play();
    		return;
    	}
    	myButton3.setVisible(false);
    	kunplayerkuntaselectkorse[per[randomInt1][i]]=2;
	    kunbuttonekunplayer[2]=per[randomInt1][i];
	    if(inbutton[2]==2) score[per[randomInt1][i]]+=900;
	    else if(inbutton[2]==3) score[per[randomInt1][i]]+=1200;
	    i++;
	    if(i>=4)
	    {
	    	if(inbutton[0]==0)
	    	{
	    		myButton2.setVisible(true);
	    		myButton3.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[0]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[0];
	    	}
	    	else if(inbutton[1]==0)
	    	{
	    		myButton1.setVisible(true);
	    		myButton3.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[1]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[1];
	    	}
	    	else if(inbutton[2]==0)
	    	{
	    		myButton1.setVisible(true);
	    		myButton2.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[2]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[2];
	    	}
	    	else
	    	{
	    		myButton1.setVisible(true);
	    		myButton2.setVisible(true);
	    		myButton3.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[3]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[3];
	    	}
	    }
	    else
	    {
	    	myLabel.setText(players[per[randomInt1][i]]+ " ! select a box..");
	    	myLabel.setVisible(true);
	    }
    }
    @FXML
    public void button4() {
    	Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
	    MediaPlayer mediaPlayer = new MediaPlayer(music);
	    if(Main.key) mediaPlayer.play();

    	if(j>turn|| flag==false) return;
    	if(i>=4)
    	{
    		
    		if(inbutton[3]!=1)
    		{
    			myLabel.setText(":( THIEF is not here!!!");
    			score[kunbuttonekunplayer[c]]+=500;
    			score[p]+=0;
    			s1[0]="0";
    			s1[1]="500";
    		}
    		else
    		{
    			myLabel.setText(":3..Hehe...THIEF is caught!!!");
    			score[kunbuttonekunplayer[c]]+=0;
    			score[p]+=500;
    		}
    		
    		sc1.setText(Integer.toString(score[0]));
    		sc2.setText(Integer.toString(score[1]));
    		sc3.setText(Integer.toString(score[2]));
    		sc4.setText(Integer.toString(score[3]));
    		myButton1.setVisible(true);
    		myButton2.setVisible(true);
    		myButton3.setVisible(true);
    		myButton4.setVisible(true);
    		myButton1.setText(players[kunbuttonekunplayer[0]]+"\n"+s[inbutton[0]]+"!\n"+s1[inbutton[0]]);
    		myButton2.setText(players[kunbuttonekunplayer[1]]+"\n"+s[inbutton[1]]+"!\n"+s1[inbutton[1]]);
    		myButton3.setText(players[kunbuttonekunplayer[2]]+"\n"+s[inbutton[2]]+"!\n"+s1[inbutton[2]]);
    		myButton4.setText(players[kunbuttonekunplayer[3]]+"\n"+s[inbutton[3]]+"!\n"+s1[inbutton[3]]);
    		flag=false;
    		s1[0]="500";
			s1[1]="0";
    		PauseTransition pause = new PauseTransition(Duration.seconds(gap));
    		pause.setOnFinished(event -> {if(j<turn) 
    		{
    			myLabel.setVisible(false);
    			startButton.setText("Click here for next turn");
    			startButton.setVisible(true);
    			myButton1.setVisible(false);
        		myButton2.setVisible(false);
        		myButton3.setVisible(false);
        		myButton4.setVisible(false);
        		flag=true;
    		}
    		else
    		{
    			myLabel.setVisible(false);
    			nextButton.setVisible(true);
    			turnLabel.setVisible(false);
    			myButton1.setVisible(false);
        		myButton2.setVisible(false);
        		myButton3.setVisible(false);
        		myButton4.setVisible(false);
        		flag=true;
    		}
    		});
    		pause.play();
    		return;
    	}
    	myButton4.setVisible(false);
    	kunplayerkuntaselectkorse[per[randomInt1][i]]=3;
	    kunbuttonekunplayer[3]=per[randomInt1][i];
	    if(inbutton[3]==2) score[per[randomInt1][i]]+=900;
	    else if(inbutton[3]==3) score[per[randomInt1][i]]+=1200;
	    i++;
	    if(i>=4)
	    {
	    	if(inbutton[0]==0)
	    	{
	    		myButton2.setVisible(true);
	    		myButton3.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[0]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[0];
	    	}
	    	else if(inbutton[1]==0)
	    	{
	    		myButton1.setVisible(true);
	    		myButton3.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[1]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[1];
	    	}
	    	else if(inbutton[2]==0)
	    	{
	    		myButton1.setVisible(true);
	    		myButton2.setVisible(true);
	    		myButton4.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[2]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[2];
	    	}
	    	else
	    	{
	    		myButton1.setVisible(true);
	    		myButton2.setVisible(true);
	    		myButton3.setVisible(true);
	    		myLabel.setText(players[kunbuttonekunplayer[3]]+"..Hey POLICE!Find the THIEF!!");
	    		myLabel.setVisible(true);
	    		p=kunbuttonekunplayer[3];
	    	}
	    }
	    else
	    {
	    	myLabel.setText(players[per[randomInt1][i]]+ " ! select a box..");
	    	myLabel.setVisible(true);
	    }
    }
    public void Distribute()
    {
    	 j++;
    	 if(j>=turn) turnLabel.setText("Last Turn");
    	 else turnLabel.setText("Turn "+j);
    	 Random random = new Random();
    	 int randomInt3 = random.nextInt(per.length);
	     inbutton[0]=per[randomInt3][0];
	     inbutton[1]=per[randomInt3][1];
	     inbutton[2]=per[randomInt3][2];
	     inbutton[3]=per[randomInt3][3];
	     if(inbutton[0]==1) c=0;
	     else if(inbutton[1]==1) c=1;
	     else if(inbutton[2]==1) c=2;
	     else c=3;
    }
    @FXML
    private void start()
    {	
    	myLabel.setVisible(true);
    	Media music = new Media(getClass().getResource("buttonclick1.mp3").toString());
	    MediaPlayer mediaPlayer = new MediaPlayer(music);
	    if(Main.key) mediaPlayer.play();

	     startButton.setVisible(false);
	     myButton1.setVisible(true);
 		 myButton2.setVisible(true);
 		 myButton3.setVisible(true);
 		 myButton4.setVisible(true);
 		 mb();
	     Random random = new Random();
	     randomInt1 = random.nextInt(per.length);
	     Distribute();
	     myLabel.setText(players[per[randomInt1][0]]+ " ! select a box..");
	     i=0;
    }
    
     
    @FXML
    public void initialize()
    {
    	 FadeTransition fadeInOut = new FadeTransition(Duration.seconds(1),startButton);
	     fadeInOut.setFromValue(0.3);
	     fadeInOut.setToValue(1.0);
	     fadeInOut.setAutoReverse(true);
	     fadeInOut.setCycleCount(FadeTransition.INDEFINITE);
	     fadeInOut.play();
	     nextButton.setVisible(false);
	     
	     FadeTransition fadeInOut2 = new FadeTransition(Duration.seconds(1),turnLabel);
	     fadeInOut2.setFromValue(0.4);
	     fadeInOut2.setToValue(1.0);
	     fadeInOut2.setAutoReverse(true);
	     fadeInOut2.setCycleCount(FadeTransition.INDEFINITE);
	     fadeInOut2.play();
	     player1.setText(pl1);
	     player2.setText(pl2);
	     player3.setText(pl3);
	     player4.setText(pl4);
	     players[0]=pl1;
	     players[1]=pl2;
	     players[2]=pl3;
	     players[3]=pl4;
	     myButton1.setVisible(false);
 		 myButton2.setVisible(false);
 		 myButton3.setVisible(false);
 		 myButton4.setVisible(false);
    }
}
