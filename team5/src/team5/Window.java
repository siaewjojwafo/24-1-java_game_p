package team5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Window extends JFrame {
	CardLayout cardLayout = new CardLayout();
	JPanel panel;
	JFrame frameH;
	JFrame frameP;
	ShootingGame sg = new ShootingGame();
	
	JTextField InputName = new JTextField(8);
	private String name;
	JLabel PlayerName = new JLabel();
	private int width = getWidth();
	private int height = getHeight();
	private int Score = sg.getScore();
	
	public Window() {
		
		panel = new JPanel(cardLayout);
		frameH = new JFrame("Help");
		frameP = new JFrame("Pause");
		
		String Path = "./src/images/";
		ImageIcon Backimage = new ImageIcon(Path + "StartImage.png");
		ImageIcon Helpimage = new ImageIcon(Path + "HelpImage.png");
		ImageIcon Endimage = new ImageIcon(Path + "EndImage.png");
		ImageIcon StartButton1 = new ImageIcon(Path + "StartButton1.png");
		ImageIcon StartButton2 = new ImageIcon(Path + "StartButton2.png");
		ImageIcon StartButton3 = new ImageIcon(Path + "StartButton3.png");
		ImageIcon HelpButton1 = new ImageIcon(Path + "HelpButton1.png");
		ImageIcon HelpButton2 = new ImageIcon(Path + "HelpButton2.png");
		ImageIcon HelpButton3 = new ImageIcon(Path + "HelpButton3.png");
		ImageIcon PauseButton1 = new ImageIcon(Path + "PauseButton1.png");
		ImageIcon PauseButton2 = new ImageIcon(Path + "PauseButton2.png");
		ImageIcon PauseButton3 = new ImageIcon(Path + "PauseButton3.png");
		
		JLabel HelpImageLabel = new JLabel();
		HelpImageLabel.setIcon(Helpimage);
		
		JPanel StartC = new JPanel(new BorderLayout()) {
		    @Override
		    protected void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        g.drawImage(Backimage.getImage(), 0, 0, getWidth(), getHeight(), this);
		    }
		};
		
		JPanel RunC = sg;
		
		JPanel EndC = new JPanel(new BorderLayout()) {
		    @Override
		    protected void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        g.drawImage(Endimage.getImage(), 0, 0, getWidth(), getHeight(), this);
		    }
		};
		
		panel.add(StartC, "StartC");
		panel.add(RunC, "RunC");
		panel.add(EndC, "EndC");

		RunC.addKeyListener(sg.new ShipControl());
		RunC.setFocusable(true);
		
		JButton startbtn = new JButton(StartButton1);
		startbtn.setPreferredSize(new Dimension(100, 30));
		startbtn.setRolloverIcon(StartButton2);
		startbtn.setPressedIcon(StartButton3);
		startbtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				if(InputName.getText().isEmpty())
					name = "Player";
				else
					name = InputName.getText();
				PlayerName.setText(name);
				cardLayout.show(panel, "RunC");
		        sg.start();
		        sg.requestFocusInWindow();
			}
		});
		JButton helpbtn = new JButton(HelpButton1);
		helpbtn.setPreferredSize(new Dimension(30, 30));
		helpbtn.setRolloverIcon(HelpButton2);
		helpbtn.setPressedIcon(HelpButton3);
		helpbtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				frameH.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
				frameH.setResizable(false);

				frameH.add(HelpImageLabel);
		       
		        frameH.pack();
		        frameH.setLocationRelativeTo(null);
		        frameH.setVisible(true);
			}
		});
		JPanel buttonPanel = new JPanel();
		buttonPanel.setOpaque(false);
		buttonPanel.setLayout(new FlowLayout());

		buttonPanel.add(InputName);
		buttonPanel.add(startbtn);
		buttonPanel.add(helpbtn);

		StartC.add(buttonPanel, BorderLayout.SOUTH);
		
		JButton pausebtn = new JButton(PauseButton1);
		pausebtn.setPreferredSize(new Dimension(100, 30));
		JButton restart = new JButton("재시작");
        JButton EndGame = new JButton("여기서 게임 종료하기");
        JButton GameContinue = new JButton("계속하기");
        
        pausebtn.setRolloverIcon(PauseButton2);
		pausebtn.setPressedIcon(PauseButton3);
        
		pausebtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				sg.stopGame();
				frameP.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		        frameP.setSize(200, 150);
		        frameP.setBackground(Color.PINK);
		        
		        JPanel pausebtnPanel = new JPanel(new FlowLayout());
		        
		        pausebtnPanel.add(restart);
		        pausebtnPanel.add(EndGame);
		        pausebtnPanel.add(GameContinue);
		        
		        frameP.add(pausebtnPanel);
		        frameP.setLocationRelativeTo(null);
		        frameP.setResizable(false);
		        frameP.setVisible(true);

			}
		});
		restart.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				frameP.setVisible(false);
				sg.restartGame();
				cardLayout.show(panel, "RunC");
				sg.requestFocusInWindow();
			}
		});
		EndGame.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				frameP.setVisible(false);
				pausebtn.setVisible(false);
				showEndC();
			}
		});
		GameContinue.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				frameP.setVisible(false);
				sg.continueGame();
				sg.requestFocusInWindow();
			}
		});
		
		PlayerName.setForeground(Color.WHITE);
		PlayerName.setFont(new Font("Arial", Font.BOLD, 18)); 
		
		JPanel gamePanel = new JPanel();
		gamePanel.setOpaque(false);
		gamePanel.setLayout(new FlowLayout());
		gamePanel.add(PlayerName);
		gamePanel.add(pausebtn);
		RunC.add(gamePanel, BorderLayout.CENTER);
		
		
		JPanel EndPanel = new JPanel();
		EndPanel.setOpaque(false);
		EndPanel.setLayout(new FlowLayout());
		
		JButton GoStart = new JButton("시작화면으로");
		GoStart.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(panel, "StartC");
				pausebtn.setVisible(true);
				sg.resetGame();
			}
		});
		
		JButton Exit = new JButton("게임 종료하기");
		Exit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		
		EndPanel.add(GoStart);
		EndPanel.add(Exit);
		EndC.add(EndPanel, BorderLayout.LINE_START);
		
		add(panel, BorderLayout.CENTER);
        
		
		setTitle("ShootingGame");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
	}
	
	public void showEndC() {
		sg.stopGame();
		cardLayout.show(panel, "EndC");
	}
}