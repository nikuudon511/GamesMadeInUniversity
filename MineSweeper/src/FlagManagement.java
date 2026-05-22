
public class FlagManagement {
	boolean flag; //プレイしている間true
	boolean menu; //メニュー画面の間true
	boolean game; //ゲーム画面中true
	boolean config; //設定画面中true
	boolean ranking; //ランキング画面中true
	
	FlagManagement()
	{
		flag = true;
		menu = true;
		game = false;
		config = false;
		ranking = false;
	}
	
	void goMenu()
	{
		menu = true;
		game = false;
		config = false;
		ranking = false;
	}
	
	void goGame()
	{
		menu = false;
		game = true;
		config = false;
		ranking = false;
	}
	
	void goConfig()
	{
		menu = false;
		game = false;
		config = true;
		ranking = false;
	}
	
	void goRanking()
	{
		menu = false;
		game = false;
		config = false;
		ranking = true;
	}
	
	void finish()
	{
		flag = false;
		menu = false;
		game = false;
		config = false;
		ranking = false;
	}
	/*
	public String toString()
	{
		return("flag:"+ flag + " menu:" + menu + " game:" + game + " config:" + config + " ranking:" + ranking);
	}
	*/
}