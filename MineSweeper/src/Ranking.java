import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ranking 
{
	BufferedWriter writer1, writer2, writer3, writer4;
	String dif[] = {"", "Easy", "Middle", "Hard", "Hell"};
	void saveRecord() throws Exception 
	{
		try{
			switch (Main.difficulty) 
			{
				case 1:
				writer1 = new BufferedWriter(new FileWriter("Easy.txt", true));
				writer1.write(MinesweeperTimer.seconds + "\n");
				writer1.flush(); // バッファをフラッシュしてテキストファイルに書き込む
				break;
			
				case 2:
				writer2 = new BufferedWriter(new FileWriter("Middle.txt", true));
				writer2.write(MinesweeperTimer.seconds + "\n");
				writer2.flush(); 
				break;

				case 3:
				writer3 = new BufferedWriter(new FileWriter("Hard.txt", true));
				writer3.write(MinesweeperTimer.seconds + "\n");
				writer3.flush();
				break;

				case 4:
				writer4 = new BufferedWriter(new FileWriter("Hell.txt", true));
				writer4.write(MinesweeperTimer.seconds + "\n");
				writer4.flush();
				break;
						
				default:
				throw new Exception();
			}
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	void showRanking() throws Exception 
	{
		List<Integer> records = loadRecords();
		Collections.sort(records);
		
		System.out.println("\t" + "難易度：" + dif[Main.difficulty]);
		for (int i = 0; i < Math.min(5, records.size()); i++) 
		{
			System.out.println((i + 1) + ". " + records.get(i) + " seconds");
		}
	}
	
	private List<Integer> loadRecords() throws Exception 
	{
		List<Integer> records = new ArrayList<>();
		BufferedReader reader;
		try{
			reader = new BufferedReader(new FileReader(dif[Main.difficulty] + ".txt"));			
			String line;
			while ((line = reader.readLine()) != null)
			{
				records.add(Integer.parseInt(line));
			}
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		return records;
	}
}