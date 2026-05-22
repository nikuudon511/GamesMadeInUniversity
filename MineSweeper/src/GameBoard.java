
public class GameBoard 
{
	int boardSize;
	Block[][] board;
	
	GameBoard(int boardSize) 
	{
		this.boardSize = boardSize;
		this.board = new Block[boardSize][boardSize];
		for(int x = 0; x < boardSize; x ++)
		{
			for(int y = 0; y < boardSize; y ++)
			{
				this.board[x][y] = new Block();
			}
		}
	}
	/*
	public String toString() 
	{
		return("boardSize: " + boardSize + "×" + boardSize);
	}
	*/
}

class Block 
{
	int bombNumber;
	//int aroundBombNumber;
	boolean isOpened;
	boolean isFlag;
	
	Block()
	{
		bombNumber = 0;
		//aroundBombNumber = 0;
		isOpened = false;
		isFlag = false;
	}
}