package project2;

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
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
//
import java.util.ArrayList;

public class GUI__2048 extends Application
{

	Cell[][] tiles = new Cell[4][4];
	int[][] board = new int[][] {{0,2, 4, 8}, {8, 16, 32, 64}, {32, 64, 128, 256}, {256, 1024,2048, 4096}};
	GridPane gp = new GridPane();
	
	
	int Score = 0;
	int Moves = 0;
	
	Label lblMoves;
	Label lblScore;
	@Override
	public void start(Stage primaryStage)
	{
		System.out.println("Starting... ");
		primaryStage = setupUI(primaryStage);
		
		updateBoard();
		primaryStage.show();
		
	}

	Stage setupUI(Stage S)
	{
		
		//Cell C = new Cell();
		//C.setLabel(64);
		//Scene sc = new Scene(C);
		//S.setScene(sc);
		
		Rectangle R = new Rectangle(618, 618);
		R.setFill(Color.rgb(156,  138, 122));
		
		GridPane gp = new GridPane();
		gp.setHgap(18);
		gp.setVgap(18);
		
		StackPane sp = new StackPane();
		sp.getChildren().addAll(R, gp);
		//sp.setMargin(gp,  new Insets(18,18,18,18));
		
	for (int j = 0; j<4; j++)
	{
		for (int i =0; i<4; i++)
		{
			tiles[j][i] = new Cell();
			tiles[j][i].setLabel(board[j][i]);
			gp.add(tiles[j][i], j, i);
			
		}	
	}
	
	
		Button btnLoad = new Button("Load"); btnLoad.setMinHeight(50); btnLoad.setMinWidth(102); btnLoad.setFont(Font.font("Arial", 24));
		Button btnSave = new Button("Save"); btnSave.setMinHeight(50); btnSave.setMinWidth(102); btnLoad.setFont(Font.font("Arial", 24));
		Button btnHelp = new Button("Help"); btnHelp.setMinHeight(50); btnHelp.setMinWidth(102); btnLoad.setFont(Font.font("Arial", 24));
		Button btnExit = new Button("Exit"); btnExit.setMinHeight(50); btnExit.setMinWidth(102); btnLoad.setFont(Font.font("Arial", 24));
		HBox buttonBox = new HBox();
		buttonBox.setAlignment(Pos.CENTER);
		buttonBox.setSpacing(42);
		buttonBox.setMinWidth(618);
		buttonBox.setMinHeight(134);
		buttonBox.setMaxWidth(618);
		buttonBox.setMaxHeight(134);
		buttonBox.getChildren().addAll(btnLoad, btnSave, btnHelp, btnExit);
		
		//Scene sc = new Scene(buttonBox);
		//S.setScene(sc);
				
				
		Label lblScoreLabel = new Label("Score: "); lblScoreLabel.setFont(Font.font("Arial", 36));
		Label lblScore = new Label("0"); lblScoreLabel.setFont(Font.font("Arial", 36));
		Label dummy = new Label("     ");
		Label lblMovesLabel = new Label("Moves: "); lblScoreLabel.setFont(Font.font("Arial", 36));
		Label lblMoves = new Label("0"); lblScoreLabel.setFont(Font.font("Arial", 36));
		FlowPane labelsBox = new FlowPane();
		labelsBox.setHgap(32);
		labelsBox.setAlignment(Pos.CENTER);
		labelsBox.setMinWidth(618);
		labelsBox.setMaxWidth(618);
		labelsBox.setMinHeight(134);
		labelsBox.setMinHeight(134);
		labelsBox.getChildren().addAll(lblScoreLabel, lblScore,dummy, lblMovesLabel, lblMoves);
		
		//Scene sc = new Scene(labelsBox);
		//S.setScene(sc);
		
		BorderPane UI = new BorderPane();
		UI.setTop(labelsBox);
		UI.setBottom(buttonBox);
		UI.setCenter(sp);
		UI.setLeft(null);
		UI.setRight(null);
		UI.setBackground(new Background( new BackgroundFill(Color.rgb(156,  138,  122), null, null)));
		
		Scene sc = new Scene(UI);
		S.setScene(sc);
		
		return S;
	}
	
	private void updateBoard()
	{
		for (int i =0; i<4; i++)
			for(int j =0; j<4; j++)
			{
			//	tiles[i][j].setLabel[board]
			}
	}
	
	
	private class Cell extends StackPane
	{
		Rectangle R = new Rectangle(132, 132);
		Label lbl = new Label();
		
		
		
		//cell    background RGB  text fill RGB
final int[][] FillColors = {{ 0, 189, 172, 151, 0, 0, 0},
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
		public void setLabel(int cellValue)
		{
			lbl.setText((cellValue == 0) ? ("") : (cellValue + ""));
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
