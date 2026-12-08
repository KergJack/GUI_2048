//author: Jack Kerg
//Prof: Thomas
//Date:5/1/25
//using javafx this creates a visual representation of the game 2048 with working buttons
//you can ask for help, exit the game, save the game, load a game, or undo your last inputs
//in this game you move your arrow keys to move and combine the number blocks on the screen
//in an attempt to reach the number 2048. once completed, the user will be given a prompt
//to continue playing the game or to quit. if the user has run out of moves, the game will
//display a game over message and automatically close.

import java.io.*;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
//
import javafx.scene.control.Button;
import javafx.scene.control.Label;
//
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
//
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
//
import javafx.geometry.Pos;
import javafx.geometry.Insets;
//

//import statements for methods

public class GUIPractice extends Application //extends application for javafx
{

	Cell[][] tiles = new Cell[4][4];
	int[][] board = new int[4][4]; //{{0,0, 0, 0}, {2, 0, 0, 64}, {0, 0, 128, 256}, {4, 0,0, 4096}};
	int[][][] undo = new int[10][4][4]; //holds the undos for the board
	ArrayList<int[]> empty = new ArrayList<>();
	GridPane gp = new GridPane();
	int highScore;
	int Score = 0;//initializing variables
	int Moves = 0;
	int counter = 0; //counts the amount of undos
	int [] undoScore = new int[10]; //holds the undos for score
	int completed = 0;// checks to see if you got the win message
	int startCheck =0; //checks to see if i already made the beggining board
	
	Label lblMoves;//initializing variables
	Label lblScore;
	
	@Override
	public void start(Stage primaryStage) //displays the game
	{
		System.out.println("Starting... ");
		primaryStage = setupUI(primaryStage);
		
		updateBoard();
		primaryStage.show();
		gp.requestFocus();
	}
	
	
	Stage setupUI(Stage S)//creates the games interface
	{
		
		//Cell C = new Cell();
		//C.setLabel(64);
		//Scene sc = new Scene(C);
		//S.setScene(sc);
		
		Rectangle R = new Rectangle(618, 618);
		R.setFill(Color.rgb(156,  138, 122));
		
	//	GridPane gp = new GridPane();
		gp.setHgap(18);
		gp.setVgap(18);
		
		StackPane sp = new StackPane();
		sp.getChildren().addAll(R, gp);
		sp.setMargin(gp,  new Insets(18,18,18,18));
		
	for (int j = 0; j<4; j++)
	{
		for (int i =0; i<4; i++)
		{
			tiles[j][i] = new Cell();
			tiles[j][i].setLabel(board[j][i]);
			gp.add(tiles[j][i], j, i);
			
		}	
	}
	
		//creating 4 buttons
		Button btnLoad = new Button("Load"); btnLoad.setMinHeight(50); btnLoad.setMinWidth(102); btnLoad.setFont(Font.font("Arial", 24));
		Button btnSave = new Button("Save"); btnSave.setMinHeight(50); btnSave.setMinWidth(102); btnSave.setFont(Font.font("Arial", 24));
		Button btnHelp = new Button("Help"); btnHelp.setMinHeight(50); btnHelp.setMinWidth(102); btnHelp.setFont(Font.font("Arial", 24));
		Button btnExit = new Button("Exit"); btnExit.setMinHeight(50); btnExit.setMinWidth(102); btnExit.setFont(Font.font("Arial", 24));
		HBox buttonBox = new HBox();
		buttonBox.setAlignment(Pos.CENTER); // all formatting for buttons
		buttonBox.setSpacing(42);
		buttonBox.setMinWidth(618);
		buttonBox.setMinHeight(134);
		buttonBox.setMaxWidth(618);
		buttonBox.setMaxHeight(134);
		buttonBox.getChildren().addAll(btnLoad, btnSave, btnHelp, btnExit);
		
		btnLoad.setOnAction( e -> 
		{
			load(); // if you click help button will load the last saved board
		});
		btnSave.setOnAction( e -> 
		{
			save(); // if you click help button will save the board
		});
		btnHelp.setOnAction( e -> 
		{
			callHelp(); // if you click help button will call help method
		});
		btnExit.setOnAction( e -> 
		{
			System.exit(0); //if you click exit button it will close
		});
				//creates 5 labels
		Label lblScoreLabel = new Label("Score: "); lblScoreLabel.setFont(Font.font("Arial", 36));
		Label lblScore = new Label(Integer.toString(Score)); lblScore.setFont(Font.font("Arial", 36));
		Label dummy = new Label("     "); //added to improve spacing for formatting
		Label lblMovesLabel = new Label("Moves: "); lblMovesLabel.setFont(Font.font("Arial", 36));
		Label lblMoves = new Label(Integer.toString(Moves)); lblMoves.setFont(Font.font("Arial", 36));
		FlowPane labelsBox = new FlowPane();
		labelsBox.setHgap(32);
		labelsBox.setAlignment(Pos.CENTER); //all formatting for labels
		labelsBox.setMinWidth(618);
		labelsBox.setMaxWidth(618);
		labelsBox.setMinHeight(134);
		labelsBox.setMinHeight(134);
		labelsBox.getChildren().addAll(lblScoreLabel, lblScore,dummy, lblMovesLabel, lblMoves);
		
		BorderPane UI = new BorderPane(); //puts the game together
		UI.setTop(labelsBox);//labels at top
		UI.setBottom(buttonBox);//buttons at bottom
		UI.setCenter(sp);//game in middle
		UI.setLeft(null);//nothing to left
		UI.setRight(null);//nothing to right
		UI.setBackground(new Background( new BackgroundFill(Color.rgb(156,  138,  122), null, null)));
		//creates a background color
		
		if(startCheck==0) //checks if the begin board was made
			gameStart();
			
		gp.requestFocus(); //calls focus to gp
		gp.setOnKeyPressed( e ->
		{ //reads what key was selected
			
			for(int i = 0; i<=3; i++) 
				for(int j = 0; j<=3; j++)
				{
					undo[Moves%10][i][j] = board[i][j]; //sets the value of previous boards for undo
				}
				undoScore[Moves%10] = Score; //sets the values of previous scores
				if (completed == 0)//checks if the 2048 message was displayed
				{
				for(int i = 0; i<=3; i++) 
					for(int j = 0; j<=3; j++)
					{
						
						if(board[i][j] == 2048)
						{
							is2048(); //loops through to see if there is a 2048
							completed = 1;
							break;
						}
					}
				}
				
			switch (e.getCode()) //switch statement to see what keys are being interacted with
			{
			case RIGHT: {if(canMoveRight()) {   moveRight(); addValue();updateBoard();}break;} //checks if they hit right arrow key and if they can move that way it will also update the board and add a tile
			case LEFT: {if(canMoveLeft()) {  moveLeft(); addValue();updateBoard();}break;}
			case DOWN: {if(canMoveDown()) {  moveDown(); addValue();updateBoard();}e.consume(); break;} //consumes to make sure it stays off the buttons below
			case UP: {if(canMoveUp()) {  moveUp(); addValue();updateBoard();}break;}
			case X: {if(e.isAltDown()) System.exit(0); break;} //checks to see if the alt key is pushed down with the x key if its true it will exit
			case Z: {if(e.isControlDown() && Moves>9 && counter !=10)  changeBoard(); break;} //checks to see if ctrl is pushed down with z and will undo the last move up to 10 times
			case H: {if(e.isAltDown())   callHelp();   break;}
			case S: {if(e.isAltDown()) save();  break;}
			case L: {if(e.isAltDown()) load(); lblMoves.setText(Integer.toString(Moves)); lblScore.setText(Integer.toString(Score)); updateBoard(); break;}//updates titles and loads board
			default:     break;
			}
			lblMoves.setText(Integer.toString(Moves)); //updates the labels
			lblScore.setText(Integer.toString(Score));
			if(canMoveRight() == false && canMoveLeft() == false && canMoveUp() == false && canMoveDown() == false)
			{ //checks to see if the player has no moves left
				highscore();//scans in old highscore to compare
				//Timer timer = new Timer(); //creating a timer
				
				//System.out.print(highScore);
			/*	if(Score>highScore)
				{
					///
					///
					///
					///
					///
					///highscore works the display does not!!!!
					///I could not work the timers correctly
					///
					///
					///
					///
					highScore = Score; //score becomes the new highscore
					highscoreStore(); //stores inside the file

					Label lblhs = new Label("New HighScore: " + Integer.toString(highScore)); lblhs.setFont(Font.font("Arial", 30));
					FlowPane hsPane = new FlowPane();// displays game over in a new pop up
					hsPane.setMinWidth(618);//formatting for text
					hsPane.setMaxWidth(618);
					hsPane.setMinHeight(134);
					hsPane.setMinHeight(134);
					hsPane.getChildren().add(lblhs);
					Scene hsScene = new Scene(hsPane);
					Stage hsStage = new Stage();
					hsStage.setScene(hsScene);
					
					TimerTask task = new TimerTask() { //creates a timer event that exits after 5 seconds
			    	public void run() {
			    		
			    		hsStage.show(); 	 
			    	    
					}
						
					};
					timer.schedule(task,5000); //5000 milliseconds on timer
					hsStage.close();//supposed to close after 5 seconds
					
				} */
				Timer timer3 = new Timer();
				Label lblend = new Label("Game Over!"); lblend.setFont(Font.font("Arial", 36));
				FlowPane endPane = new FlowPane();// displays game over in a new pop up
				endPane.setMinWidth(618);//formatting for text
				endPane.setMaxWidth(618);
				endPane.setMinHeight(134);
				endPane.setMinHeight(134);
				endPane.getChildren().add(lblend);
				Scene endScene = new Scene(endPane);
				Stage endStage = new Stage();
				endStage.setScene(endScene);
			    TimerTask task3 = new TimerTask() { //creates a timer event that exits after 2 seconds
					public void run() {
		    		System.exit(0); //ends the game and closes
				}
					
				};
				timer3.schedule(task3,2000); //2000 milliseconds on timer
				
				endStage.show();
				
				
			}
		});
				
		
		
		Scene sc = new Scene(UI);
		S.setScene(sc);
		
		
		
		return S;
		
	}
	private void gameStart() //adds 2 random squares at start of match
	{
		for(int i = 0; i<=3; i++) 
			for(int j = 0; j<=3; j++) //loops board
			{
				if(board[i][j] == 0)
					empty.add(new int[] {i,j}); //finds locations of 0s (all locations)
				 
			}
				for(int k =0; k<2; k++) //loops so its creates 2
				{
				int index = (int)(Math.random()*empty.size());
				int[] emptyCell = empty.get(index); //selects random location
				if(Math.random()<0.9)
				{
					board[emptyCell[0]][emptyCell[1]] = 2;
				}
				else
					board[emptyCell[0]][emptyCell[1]] = 4;
				}
			empty.clear(); //clears list so it wont repeat
			startCheck = 1; //makes sure it wont add 2 again
			updateBoard();
	}
	private void addValue() //adds squares after each move
	{
		for(int i = 0; i<=3; i++) 
			for(int j = 0; j<=3; j++)
			{
				if(board[i][j] == 0)
					empty.add(new int[] {i,j}); //loops through and finds all 0s
				 
			}
				if(empty.isEmpty()) //if there is nowhere to go it will end quick
					return;
				
				int index = (int)(Math.random()*empty.size()); //random index for the location
				int[] emptyCell = empty.get(index);
				if(Math.random()<0.9) //generates either a 2 or 4 based on the rng
				{
					board[emptyCell[0]][emptyCell[1]] = 2;
				}
				else
					board[emptyCell[0]][emptyCell[1]] = 4;
				
			empty.clear(); //clears the list for next attempt
	}
	private void highscore()
	{
		try 
		{
			//reads in from the file
		ObjectInputStream highscore = new ObjectInputStream(new FileInputStream("HighScore.dat"));
		 highScore = (Integer) highscore.readObject(); //reads highscore and puts it into the highscore value so i can compare
		}
		catch (Exception e) //catches exception if file isnt in
		{
			return;
		}
	}
	private void highscoreStore()
	{
		try
		{
		ObjectOutputStream high = new ObjectOutputStream(new FileOutputStream("HighScore.dat"));
		high.writeObject(highScore); //stores highest highscore
		}
		catch (Exception e) //catches exception if file isnt in
		{
			return; //
		}
	}
	private void save()
	{
		
	
		try
		{
			//creating a new file to hold scores
			ObjectOutputStream save = new ObjectOutputStream(new FileOutputStream("2048.dat"));
			save.writeObject(board); //sending it the gameboard the undo board the undo score the moves and score
			save.writeObject(undo);
			save.writeObject(undoScore);
			save.writeInt(Moves);
			save.writeObject(Score);
		}
		catch (Exception e) //catches exception if file isnt in
		{
			return; //
		}
	
	}
	
	private void load()
	{
		try 
		{
			//reads in from the file
		ObjectInputStream load = new ObjectInputStream(new FileInputStream("2048.dat"));
		board = (int[][])load.readObject(); //reads the board and sets it to its value
		undo = (int[][][])load.readObject();
		undoScore = (int[])load.readObject();
		Moves = load.readInt();
		Score = (Integer)load.readObject();
		updateBoard(); //updates the final board
		}
		catch (Exception e) //catches exception if file isnt in
		{
			return;
		}
	}
	
	private void is2048() //checks to see if you won
	{
		Button btnYes = new Button("Yes"); btnYes.setMinHeight(50); btnYes.setMinWidth(102); btnYes.setFont(Font.font("Arial", 24));
		Button btnNo = new Button("No"); btnNo.setMinHeight(50); btnNo.setMinWidth(102); btnNo.setFont(Font.font("Arial", 24));
		//creates two buttons one yes other no
		Label lblText = new Label("You hit 2048! Would you like to keep playing?"); lblText.setFont(Font.font("Arial", 24));
		FlowPane textPane = new FlowPane(); //adds text
		textPane.setMinWidth(618);
		textPane.setMaxWidth(618);
		textPane.setMinHeight(134);
		textPane.setMinHeight(134);
		textPane.getChildren().add(lblText);
		
		HBox buttonBox = new HBox();
		buttonBox.setSpacing(42);
		buttonBox.setMinWidth(618);
		buttonBox.setMinHeight(134);
		buttonBox.setMaxWidth(618);
		buttonBox.setMaxHeight(134);
		buttonBox.getChildren().addAll(btnYes, btnNo);
		BorderPane groupBorder = new BorderPane();
		
		groupBorder.setTop(textPane);
		groupBorder.setCenter(buttonBox);
		Stage finalStage = new Stage();
		Scene finalScene = new Scene(groupBorder);
		finalStage.setTitle("Victory!");
		finalStage.setScene(finalScene);
		finalStage.show(); //stages everything to display on one popup
		
		btnYes.setOnAction( e -> 
		{
			finalStage.close();//checks if they want to keep playing
		});
		btnNo.setOnAction( e -> 
		{
			finalStage.close(); //checks if they want to end the game
			System.exit(0);
		});
	}
	private void callHelp()
	{//creates the help message
		
		Label lblhelp = new Label("Use the arrow keys to move the numbers to each respective side, moving two of the same numbers together will \ncombine them. The goal is to reach 2048!"); lblhelp.setFont(Font.font("Arial", 12));
		FlowPane helpPane = new FlowPane();
		helpPane.setMinWidth(618);
		helpPane.setMaxWidth(618);
		helpPane.setMinHeight(134);
		helpPane.setMinHeight(134);
		helpPane.getChildren().add(lblhelp);
		Scene helpScene = new Scene(helpPane);
		Stage helpStage = new Stage();
		helpStage.setTitle("Help");
		helpStage.setScene(helpScene); //makes and shows a message when the help button is pressed
		helpStage.show();
		
	}
	private void changeBoard()
	{ //undo method
		if(Moves%10!=0)//we revert it one move so its moves%10-1 so we check if it equals 0 so it cant go to -1
		{
			for(int i = 0; i<=3; i++) 
			for(int j = 0; j<=3; j++)
				board[i][j] = undo[(Moves%10)-1][i][j]; //reverts board to past use
			Score = undoScore[Moves%10-1];//reverts score and moves
			Moves--;
			counter++; //adds to counter so it doesnt happen more than 10 times
		}
		else
		{
			for(int i = 0; i<=3; i++) 
				for(int j = 0; j<=3; j++)
					board[i][j] = undo[9][i][j];//automatically makes it 9 because 10 doesnt exits
			Score = undoScore[9];
			Moves--;
			counter++;
		}
			updateBoard(); //updates the new board
	}
	private void moveRight()
	{
		System.out.println("entered moveRight");
		//board[0][0] = 2;
		for(int k = 0; k<4; k++)//loops multiple times so it moves all the way
		{
		    for(int i = 3; i>0; i--)
			for(int j = 3; j>=0; j--)//loops through board
			{
				//System.out.println(board[i-1][j] + "  " + board[i][j]);
				if(board[i-1][j]>0 && board[i][j] == 0 ) //checks to see if the space is empty to move right
				{
					board[i][j] = board[i-1][j]; //moves the left block into the right block
					board[i-1][j] = 0;
				}
				if(board[i-1][j] == (board[i][j])) // checks to see if the two next to eachother can combine
				{
					board[i][j] *= 2;//adds both into one
					board[i-1][j] = 0;//reverts combines into 0
					Score += board[i][j]; //adds score
				}
			}
		}
		if(counter!=0)//reduces counter so you can redo again if at limit
			counter--;
		    Moves++;
		    
		updateBoard();//updates board
		
	}
	private boolean canMoveRight()
	{
		
		for(int i = 0; i<3; i++)
		for(int j = 0; j<=3; j++)
		{
			if(board[i][j]>0 && board[i+1][j] == 0 )//checks to see if can move right
			{
				return true;
			}
			if(board[i][j] == (board[i+1][j]) && board[i][j] !=0)//checks to see if can combine
			{
				return true;
			}
		}
		return false; //auto returns false
	}
	
	private void moveLeft()
	{
		System.out.println("entered moveLeft");
		for(int k = 0; k<4; k++) //extra loop to make sure it doesnt move just once
		{
		for(int i = 0; i<3; i++)
			for(int j = 0; j<=3; j++)
			{
				if(board[i+1][j]>0 && board[i][j] == 0 ) //checks to see if can move left
				{
					board[i][j] = board[i+1][j];
					board[i+1][j] = 0;
				}
				if(board[i][j] == (board[i+1][j])) //checks to see if can combine left
				{
					board[i][j] *= 2;
					board[i+1][j] = 0; //combines left
					Score += board[i][j];
				}
			}
		}
		if(counter!=0)
			counter--;
		
		Moves++; //adds to moves
		
		updateBoard();
	}
	private boolean canMoveLeft()
	{
		for(int i = 0; i<3; i++)
			for(int j = 0; j<=3; j++)
			{
				if(board[i+1][j]>0 && board[i][j] == 0 )//checks to see if can move left
				{
					return true;
				}
				if(board[i][j] == (board[i+1][j]) && board[i][j] != 0)//checks to see if can combine left
				{
					return true;
				}
			}
			return false;
	}
	
	private void moveDown()
	{
		System.out.println("entered moveDown");
		for(int k = 0; k<4; k++)
		{
		    for(int i = 3; i>=0; i--)
			for(int j = 3; j>0; j--) //loops through board
			{
				//System.out.println(board[i-1][j] + "  " + board[i][j]);
				if(board[i][j-1]>0 && board[i][j] == 0 )//checks to see if can move down
				{
					board[i][j] = board[i][j-1];
					board[i][j-1] = 0;
				}
				if(board[i][j-1] == (board[i][j]))//checks to see if can combine down
				{
					board[i][j] *= 2;
					board[i][j-1] = 0;
					Score += board[i][j];
				}
			}
		}
		if(counter!=0)
			counter--;
		
		    Moves++;
		    
		updateBoard();
		
	}
	private boolean canMoveDown()
	{
		for(int i = 0; i<=3; i++)
			for(int j = 0; j<3; j++)
			{
				if(board[i][j]>0 && board[i][j+1] == 0 )//checks to see if can move down
				{
					return true;
				}
				if(board[i][j] == (board[i][j+1]) && board[i][j] !=0)//checks to see if can combine down
				{
					return true;
				}
			}
			return false;
	}
	
	private void moveUp()
	{
		System.out.println("entered moveUp");
		for(int k = 0; k<4; k++) //extra loop to make sure it doesnt move just once
		{
		for(int i = 0; i<=3; i++)
			for(int j = 0; j<3; j++)
			{
				if(board[i][j+1]>0 && board[i][j] == 0 ) //checks to see if can move up
				{
					board[i][j] = board[i][j+1];
					board[i][j+1] = 0;
				}
				if(board[i][j] == (board[i][j+1])) //checks to see if can combine up
				{
					board[i][j] *= 2;
					board[i][j+1] = 0;
					Score += board[i][j];
				}
			}
		}
		if(counter!=0)
			counter--;
		
		Moves++;
		
		updateBoard();
		
	}
	private boolean canMoveUp()
	{
		for(int i = 0; i<=3; i++)
			for(int j = 0; j<3; j++)
			{
				if(board[i][j+1]>0 && board[i][j] == 0 )//checks to see if can move up
				{
					return true;
				}
				if(board[i][j] == (board[i][j+1]) && board[i][j] != 0)//checks to see if can combine up
				{
					return true;
				}
			}
			return false;
		
	}
	
	private void updateBoard()
	{
		for (int i =0; i<4; i++)
			for(int j =0; j<4; j++)
			{
				tiles[i][j].setLabel(board[i][j]); //resets the board using the tiles array to set colors
			}
	}
	
	
	private class Cell extends StackPane
	{
		Rectangle R = new Rectangle(132, 132);
		Label lbl = new Label();
		
		
		
		//cell    background RGB  text fill RGB
final int[][] FillColors = {{ 0, 189, 172, 151, 0, 0, 0}, //an array for the colors and rgb values
							{ 2, 238, 228, 218, 117, 100, 82},
							{ 4, 235, 216, 182, 117, 100, 82},
							{ 8, 241, 175, 116, 255, 255, 255},
							{ 16, 246, 145, 94, 255, 255, 255},
							{ 32, 246, 123, 93, 255, 255, 255},
							{ 64, 246, 96, 61, 255, 255, 255},
							{ 128, 242, 209, 97, 255, 255, 255},
							{ 256, 243, 205, 80, 255, 255, 255},
							{ 512, 246, 203, 64, 255, 255, 255},
							{ 1024, 248, 201, 48, 255, 255, 255},
							{ 2048, 255, 193, 0, 255, 255, 255},
							{ 4096, 63, 55, 46, 196, 189, 183}};
		
		
		Cell()
		{
			
			R.setFill(Color.rgb(189,  172, 151));
			R.setArcHeight(20);
			R.setArcWidth(20);
			
			lbl.setText("");
			lbl.setAlignment(Pos.CENTER);
			lbl.setFont(Font.font("Ariel", FontWeight.BOLD, 43));
			
			getChildren().addAll(R, lbl);
		
			
		}
		public void setLabel(int cellValue)//creates the rgb for each cell
		{
			lbl.setText((cellValue == 0) ? ("") : (cellValue + ""));//shows number
			for(int i =0; i< FillColors.length; i++)
			{
				if(cellValue == FillColors[i][0])
				{
					R.setFill(Color.rgb(FillColors[i][1],FillColors[i][2],FillColors[i][3]));
					lbl.setTextFill(Color.rgb(FillColors[i][4], FillColors[i][5],FillColors[i][6]));
					break;
				}
			}
			
			
		}
	} 

}
