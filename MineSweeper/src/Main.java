import java.util.Scanner;

public class Main 
{
	public static Scanner sc1 = new Scanner(System.in);
	public static Scanner sc2 = new Scanner(System.in);
	public static Scanner sc3 = new Scanner(System.in);
	
	static int boardSizeTemp = 7;
	static int bombNumberTotalTemp = 7;
	static int difficulty = 2;
	static boolean gameOver = false, gameClear = false;
	
	public static void main(String[] args)throws Exception
	{
		
		FlagManagement flagManager = new FlagManagement();
		MinesweeperTimer Timer = new MinesweeperTimer();
		Ranking Ranking = new Ranking();
		
		while(flagManager.flag)
		{
			while(flagManager.menu)
			{
				try
				{
					System.out.println("*******何を行いますか？*******");
					System.out.println("\tゲーム：1　設定：2　ランキング：3　終了：4");
					System.out.print("\tSelect number：");
					int mode1 = sc1.nextInt();
					System.out.println();
					
					switch (mode1) 
					{
					case 1:
						flagManager.goGame();
						System.out.println("*******ゲームを開始します*******");
						break;
						
					case 2:
						flagManager.goConfig();
						System.out.println("*******設定を開始します*******");
						break;
						
					case 3:
						flagManager.goRanking();
						System.out.println("*******ランキングを表示します*******");
						break;
						
					case 4:
						flagManager.finish();
						System.out.println("*******ゲームを終了します*******");
						break;
						
					default:
						throw new Exception();
					}
				}
			
				catch(IndexOutOfBoundsException e)
				{
					System.out.println("引数は1個にしてください");
				}
				
				catch(NumberFormatException e)
				{
					System.out.println("引数は整数にしてください");
				}
				
				catch(Exception e) 
				{
					System.out.println("正しく入力してください");
				}
			}
			
			while(flagManager.game)
			{

				GameBoardMineSweeper gameBoard = new GameBoardMineSweeper(boardSizeTemp, bombNumberTotalTemp);
				System.out.println(gameBoard);
				gameBoard.openCell(gameBoard.cursorX, gameBoard.cursorY);
				gameBoard.bombRandomize();
				MinesweeperTimer.seconds = 0;
				Timer.startTimer();
				Main.gameClear = false;
				
				while (!gameOver && !gameClear)
				{
					
					// ゲームボードの表示
					gameBoard.displayBoard();
					
					//爆弾の数を表示
					System.out.println("Flag left: " + gameBoard.getFlagTotal(bombNumberTotalTemp));
					
					// カーソルの位置を表示
					System.out.println("Cursor position: (" + (gameBoard.cursorX+1) + ", " + (gameBoard.cursorY+1) + ")");
					
					// 入力を受け付けて座標を移動
					System.out.print("Enter movement (wasdfoq): ");
					
					String input = sc2.nextLine();
					
					if (input.matches("[wasd]")) 
					{
						gameBoard.moveCursor(input);
					} 
					else if (input.equalsIgnoreCase("f")) 
					{
						if(gameBoard.getFlagTotal(bombNumberTotalTemp)>0 || gameBoard.board[gameBoard.cursorX][gameBoard.cursorY].isFlag)
						{
							// Fキーで旗を置く
							gameBoard.placeFlag();
						}
					} 
					else if (input.equalsIgnoreCase("o")) 
					{
						// Oキーでマスを開ける
						gameBoard.openCell(gameBoard.cursorX, gameBoard.cursorY);
					}
					else if (input.equalsIgnoreCase("q")) 
					{
						// Qキーでゲーム中止
						System.out.println("ゲームを中断しました。");
						gameClear = true;
						flagManager.goMenu();
						break;
					} 
					else
					{
						System.out.println(input + "is an Invalid input. Please enter wasd, f, o, or q.");
					}
					
					//ゲームクリア判定
					gameBoard.isClear();
				} 
				
				if (gameOver) 
				{
					Timer.stopTimer();
					gameBoard.openAllCells();
					gameBoard.displayBoard();
					System.out.println("\t\tGame Over!");
					System.out.println();
					flagManager.goMenu();
					gameOver = false;
				}
				else if (gameClear) 
				{
					Timer.stopTimer();
					gameBoard.openAllCells();
					gameBoard.displayBoard();
					System.out.println("\t\tGame Clear!");
					System.out.println("Clear time：" + MinesweeperTimer.seconds + " seconds");
					Ranking.saveRecord();
					System.out.println();
					flagManager.goMenu();
					gameClear = false;
				}
			}
			
			while(flagManager.config)
			{
				try
				{
					System.out.println("\tEasy : 1\tMiddle : 2 \tHard : 3 \tHell : 4");
					System.out.print("\tSelect number : ");
					difficulty =sc3.nextInt();
					
					switch (difficulty) 
					{
					case 1:
						boardSizeTemp = 5; bombNumberTotalTemp = 5;
						System.out.println("\tEasy に設定しました。");
						break;
					
					case 2:
						boardSizeTemp = 7; bombNumberTotalTemp = 7;
						System.out.println("\tMiddle に設定しました。");
						break;
						
					case 3:
						boardSizeTemp = 11; bombNumberTotalTemp = 20;
						System.out.println("\tHard に設定しました。");
						break;
					
					case 4:
						boardSizeTemp = 13; bombNumberTotalTemp = 40;
						System.out.println("\tHell に設定しました。");
						break;
						
					default:
						throw new Exception();
					}
					System.out.println();
					flagManager.goMenu();
				}
			
				catch(IndexOutOfBoundsException e)
				{
					System.out.println("引数は1個にしてください");
				}
				
				catch(NumberFormatException e)
				{
					System.out.println("引数は整数にしてください");			
				}
				
				catch(Exception e) 
				{
					System.out.println("正しく入力してください");
				}
			}
			
			while(flagManager.ranking)
			{
					Ranking.showRanking();
					System.out.println();
					flagManager.goMenu();
			}
		}
	}
}