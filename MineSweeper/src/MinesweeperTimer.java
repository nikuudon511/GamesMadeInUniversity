import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;

public class MinesweeperTimer 
{
	private JFrame frame;
	private static JLabel timerLabel;
	private static Timer timer;
	static int seconds = 0;
	
	public MinesweeperTimer() 
	{
		frame = new JFrame("Minesweeper Timer");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(300, 200);
		timerLabel = new JLabel("Time: 0 seconds");
		timerLabel.setHorizontalAlignment(JLabel.CENTER);
		frame.add(timerLabel, BorderLayout.CENTER);
		frame.setVisible(true);
	}
	
	public void startTimer() 
	{
		if (timer == null || !timer.isRunning()) 
		{
			timer = new Timer(1000, new ActionListener() 
									{
										@Override
										public void actionPerformed(ActionEvent e) {seconds++; updateTimerLabel();}
									});
			timer.start();
		}
	}
	
	public void stopTimer() 
	{
		if (timer != null && timer.isRunning()) 
		{
			timer.stop();
		}
	}
	
	private static void updateTimerLabel() 
	{
		timerLabel.setText("Time: " + seconds + " seconds");
	}
}