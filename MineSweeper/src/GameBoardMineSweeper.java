public class GameBoardMineSweeper extends GameBoard
{
	int bombNumberTotal;
	int cursorX;
	int cursorY;
	
	public String toString() 
	{
		return("boardSize: " + boardSize + "×" + boardSize + "\nbombNumberTotal: " + bombNumberTotal);
	}
	
	GameBoardMineSweeper(int boardSize, int bombNumberTotal)
	{
		super(boardSize);
		this.bombNumberTotal = bombNumberTotal;
		this.cursorX = cursorY = boardSize/2;
	}
	
	void bombRandomize() 
	{
		for (int i = 0; i < bombNumberTotal; i++) 
		{
			int x = (int) (boardSize * Math.random());
			int y = (int) (boardSize * Math.random());
			
			// 中央のマスは爆弾にしない
			if (x >= boardSize / 2 - 1 && x <= boardSize / 2 + 1 && y >= boardSize / 2 - 1 && y <= boardSize / 2 + 1) 
			{
				i--;
			} 
			else if (board[x][y].bombNumber == 0)
			{
				board[x][y].bombNumber = 1;
			} 
			else 
			{
				i--;
			}
		}
	}

	
	void displayBoard() 
	{
		for(int y = 0; y < boardSize; y ++) 
		{
			for(int x = 0; x < boardSize; x ++) 
			{
				if(board[x][y].isOpened) 
				{
					int num = bombNumberAround(x,y);
					if(board[x][y].bombNumber == 0)
					{
						switch (num)
						{
						case 0:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("⓪");
							}
							else
							{
								System.out.print("０");
							}
							break;
							
						case 1:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("①");
							}
							else
							{
								System.out.print("１");
							}
							break;
							
						case 2:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("②");
							}
							else
							{
								System.out.print("２");
							}	
							break;
							
						case 3:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("③");
							}
							else
							{
								System.out.print("３");
							}
							break;
							
						case 4:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("④");
							}
							else
							{
								System.out.print("４");
							}
							break;
							
						case 5:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("⑤");
							}
							else
							{
								System.out.print("５");
							};	
							break;
							
						case 6:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("⑥");
							}
							else
							{
								System.out.print("６");
							};	
							break;
							
						case 7:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("⑦");
							}
							else
							{
								System.out.print("７");
							}	
							break;
							
						case 8:
							if(board[cursorX][cursorY] == board[x][y]) 
							{
								System.out.print("⑧");
							}
							else
							{
								System.out.print("８");
							}
							break;
							
						default:
							System.out.print("？");
							break;
							
						}
					}
					else if(board[x][y].bombNumber == 1)
					{
						System.out.print("Ⓑ");
					}
				}
				else
				{
					if(board[x][y].isFlag)
					{
						if(board[cursorX][cursorY] == board[x][y]) 
						{
							System.out.print("Ⓕ");
						}
						else
						{
							System.out.print("Ｆ");
						}
					}
					else
					{
						if(board[cursorX][cursorY] == board[x][y]) 
						{
							System.out.print("○");
						}
						else
						{
							System.out.print("■");
						}
					}
				}
				System.out.print("");
			}
			System.out.println();
		}
	}

	int bombNumberAround(int x, int y)
	{
		int answer = 0;
		
		for (int i = -1; i <= 1; i ++)
		{
			for (int j = -1; j <= 1; j ++)
			{
				if((x+i >= 0 && x+i < boardSize) && (y+j >= 0 && y+j < boardSize))
				{
					answer += board[x+i][y+j].bombNumber;
				}
			}
		}
		return answer;
	}
	
	int flagNumberAround(int x, int y)
	{
		int answer = 0;
		
		for (int i = -1; i <= 1; i ++)
		{
			for (int j = -1; j <= 1; j ++)
			{
				if(i >= 0 && i < boardSize && j >= 0 && j < boardSize)
				{
					if(board[i][j].isFlag)
					{
						answer++;
					}
				}
			}
		}
		return answer;
	}
	
	void moveCursor(String input) 
	{
		switch (input)
		{
		case "w":
			if(cursorY > 0) 
			{
				cursorY --;
			}
			break;
			
		case "a":
			if(cursorX > 0) 
			{
				cursorX --;
			}
			break;
			
		case "s":
			if(cursorY < boardSize-1) 
			{
				cursorY ++;
			}
			break;
			
		case"d":
			if(cursorX < boardSize-1)
			{
				cursorX ++;
			}
			break;
			
		default:
			System.out.println("正しい入力を行ってください");
		}
	}
	
	void placeFlag()
	{
		if(!board[cursorX][cursorY].isOpened)
		{
			board[cursorX][cursorY].isFlag = !board[cursorX][cursorY].isFlag;
		}
	}
	
	int getFlagTotal(int bombNumberTotal)
	{
		for(int y = 0; y < boardSize; y ++) 
		{
			for(int x = 0; x < boardSize; x ++) 
			{
				if(board[x][y].isFlag) 
				{
					bombNumberTotal--;
				}
			}
		}
		return bombNumberTotal;
	}
	
	void openCell(int x, int y)
	{
		if(!board[x][y].isFlag)
		{
			board[x][y].isOpened = true;
			/*			if(bombNumberAround(x, y) == 0)
						{
							openCellAround(x, y);
						}*/
		}
		
		//隣接するマスを開けるもしくはbombNumberAroundとflagNumberAroundが一致する開かれたマスを再度開くと隣接する旗以外のマスを開ける
		if(bombNumberAround(cursorX, cursorY) == flagNumberAround(cursorX, cursorY)
				&& board[cursorX][cursorY].isOpened
	    		|| bombNumberAround(cursorX, cursorY) == 0 && !board[cursorX][cursorY].isOpened )
		{
			for (int i = cursorX-1; i <= cursorX+1; i++) 
			{
				for (int j = cursorY-1; j <= cursorY+1; j++) 
				{
					if((i != -1) && (i != boardSize) && (j != -1) && (j != boardSize))
					{
						if(!board[i][j].isFlag) 
						{
							board[i][j].isOpened = true;
							if(board[i][j].bombNumber == 1)
							{
								Main.gameOver = true;
							}
						}
					}
				}
			}
		}
		
		if(board[cursorX][cursorY].bombNumber == 1)
		{
			Main.gameOver = true;
		} 
	}
	
	void openCellAround(int x, int y)
	{
		for (int i = x-1; i <= x+1; i++) 
		{
			for (int j = y-1; j <= y+1; j++) 
			{
				if((i >= 0 && i < boardSize) && (j >= 0 && j < boardSize))
				{
					board[i][j].isOpened = true;
				}
			}
		}
	}
	
	void openAllCells() 
	{
		for (int y = 0; y < boardSize; y++) 
		{
			for (int x = 0; x < boardSize; x++) 
			{
				if(!board[x][y].isFlag) 
				{
					board[x][y].isOpened = true;
				}
			}
		}
	}

	void isClear() 
	{
		int num = 0;
		
		for(int y = 0; y < boardSize; y ++) 
		{
			for(int x = 0; x < boardSize; x ++) 
			{
				if(board[x][y].isOpened)
				{
					num ++;
				}
			}	
		}
		
		if (((boardSize*boardSize)-bombNumberTotal) == num) 
		{
			Main.gameClear = true;
		} 
	}
}