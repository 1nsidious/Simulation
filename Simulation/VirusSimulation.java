	import javax.swing.*;
	import java.awt.*;
	import java.util.ArrayList;
	
public class VirusSimulation extends JPanel{
	private final int CELL_SIZE = 36; //square size
	private final int GAP = 0;
	private VirusWorld world;
	private Timer timer;
//	private JButton startButton;
//	private JButton pauseButton;
	private JLabel statusLabel;
	private JButton runButton;
	private JPanel upgradePanel;
	private JPanel boardPanel;
	
	private ArrayList<JComponent> upgradeControls = new ArrayList<JComponent>();
	
//	private JSlider rowSlider;
//	private JSlider columnSlider;
	private JSlider strengthSlider;
	private JSlider healthSlider;
	private JSlider lifeTimeSlider;
	private JSlider replicationSlider;
	private JLabel strengthValue;
	private JLabel healthValue;
	private JLabel lifeTimeValue;
	private JLabel replicationValue;
	
	private int skillPoints = 20;
	private JLabel pointValue;
	private JLabel hoverCost;
	
	public VirusSimulation() { //rows,columns,strength,health,lifetime,host health,host regeneration
//		world = new VirusWorld(12,12,4,6,11,14,1);
		
		setBackground(new Color(16,25,28));
		setLayout(new BorderLayout(10,10));
		setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		
		upgradePanel = new JPanel();
		upgradePanel.setLayout(new BoxLayout(upgradePanel, BoxLayout.Y_AXIS));
		upgradePanel.setBackground(new Color(28,43,46));
		upgradePanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		
		JLabel upgradesTitle = new JLabel("Upgrades");
		upgradesTitle.setForeground(Color.WHITE);
		upgradesTitle.setFont(new Font("Arial", Font.BOLD,18));
		upgradePanel.add(upgradesTitle);
		upgradePanel.add(Box.createVerticalStrut(15));
		
		pointValue = new JLabel("Evolution Points:" + skillPoints);
		pointValue.setForeground(Color.WHITE);
		pointValue.setFont(new Font("Arial", Font.BOLD, 14));
		pointValue.setAlignmentX(Component.LEFT_ALIGNMENT);
		upgradePanel.add(pointValue);
		hoverCost = new JLabel(" ");
		hoverCost.setFont(new Font("Arial", Font.BOLD,12));
		hoverCost.setAlignmentX(Component.LEFT_ALIGNMENT);
		upgradePanel.add(hoverCost);
		upgradePanel.add(Box.createVerticalStrut(10));
		
//		rowSlider = addUpgrades("Rows",8,60,24,1);
//		columnSlider = addUpgrades("columns",8,60,24,1);
		
		strengthSlider = addUpgrades("Virus Strrength",1,100,4,1,2);
		healthSlider = addUpgrades("Virus Health",1,100,6,1,1);
		lifeTimeSlider = addUpgrades("Virus Lifetime",1,100,11,1,1);
		replicationSlider = addUpgrades("Virus Replication Rate",0,100,0,1,1);
		
		runButton = new JButton("Start");
		runButton.setAlignmentX(Component.LEFT_ALIGNMENT);
		runButton.addActionListener(e -> toggleSimulation());
		upgradePanel.add(Box.createVerticalStrut(15));
		upgradePanel.add(runButton);
		
//		JLabel title = new JLabel("Virus");
//		title.setForeground(new Color(200,225,215));
//		title.setFont(new Font("Arial", Font.BOLD,20));
//		add(title,BorderLayout.NORTH);
		statusLabel = new JLabel("upgrades");
		statusLabel.setForeground(Color.WHITE);
		upgradePanel.add(Box.createVerticalStrut(15));
		upgradePanel.add(statusLabel);
		statusLabel.setPreferredSize(new Dimension(300,75));
		statusLabel.setMaximumSize(new Dimension(300,75));
		statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		JScrollPane upgradeScroll = new JScrollPane(upgradePanel);
		upgradeScroll.setPreferredSize(new Dimension(310,500));
		upgradeScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		upgradeScroll.setBorder(null);
		add(upgradeScroll, BorderLayout.WEST);
		
		boardPanel = createBoardPanel();
		add(boardPanel, BorderLayout.CENTER);
		
//		statusLabel.setFont(new Font("Arial", Font.BOLD, 13));
		timer = new Timer(350, e->{
			world.step();
			updateStatus();
			boardPanel.repaint();
			if(world.getVirusCount() == 0) {
				finishSimulation("The Virus has been defeated");
			}
			else if(world.allCellsDestroyed()) {
				finishSimulation("The Host has been infected");
			}
		});
//		JButton startButton = new JButton("Start");
//		startButton.addActionListener(e -> timer.start());
//		JButton pauseButton = new JButton("Pause");
//		pauseButton.addActionListener(e -> timer.stop());
		
//		JPanel controls = new JPanel();
//		controls.setBackground(new Color(28,43,46));
//		statusLabel.setOpaque(true);
//		statusLabel.setBackground(new Color(28,43,46));
//		controls.setForeground(Color.WHITE);
//		controls.add(startButton);
//		controls.add(pauseButton);
//		statusLabel = new JLabel();
//		controls.add(statusLabel);
//		setLayout(new BorderLayout());
//		add(controls, BorderLayout.SOUTH);
		setPreferredSize(new Dimension(1100, 700));
//		updateStatus();
	}
	private JSlider addUpgrades(String name, int min, int max, int startingValue, int step, int baseCost) {
		JPanel upgradeRow = new JPanel(new BorderLayout(5,5));
		upgradeRow.setBackground(new Color(28,43,46));
		upgradeRow.setPreferredSize(new Dimension(265,78));
		upgradeRow.setMaximumSize(new Dimension(265,78));
		upgradeRow.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		JLabel label = new JLabel(name);
		label.setForeground(Color.WHITE);
		
		JLabel valueLabel = new JLabel(String.valueOf(startingValue));
		valueLabel.setForeground(Color.WHITE);
		JPanel labelRow = new JPanel (new BorderLayout());
		labelRow.setBackground(new Color(28,43,46));
		labelRow.add(label, BorderLayout.WEST);
		labelRow.add(valueLabel, BorderLayout.EAST);
		
//		JSlider slider = new JSlider(min,max,startingValue);
//		slider.setBackground(new Color(28,43,46));
//		int tickSpacing = (max-min) / 4;
//		if(tickSpacing < 1) {
//			tickSpacing = 1;
//		}
//		slider.setMajorTickSpacing(tickSpacing);
//		slider.setPaintTicks(true);

		JProgressBar bar = new JProgressBar(min,max);
		bar.setValue(min);
		bar.setForeground(new Color(90,185,140));
		bar.setBackground(new Color(16,25,28));
		JSlider slider = new JSlider(min,max,startingValue);
		slider.setVisible(false);
		
		JButton minusButton = new JButton("-");
		JButton plusButton = new JButton("+");
		
		final int[] pointsBought = {0};
		minusButton.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseEntered(java.awt.event.MouseEvent e) {
				if(slider.getValue() > min && pointsBought[0] > 0) {
					int refundCost = baseCost;
					for(int i = 1; i < pointsBought[0]; i++) {
						refundCost = refundCost * 2;
					}
					hoverCost.setForeground(Color.RED);
					hoverCost.setText("+"+ refundCost + "Evolution points");
				}
			}
			@Override
			public void mouseExited(java.awt.event.MouseEvent e) {
				hoverCost.setText(" ");
			}
		});
		
		minusButton.addActionListener(e -> {
//			int newValue = slider.getValue() - step;
//			if(newValue < min) {
//				newValue = min;
//			}
//			slider.setValue(newValue);
			int newValue = slider.getValue() - step;
			if(newValue >= min && pointsBought[0] > 0) {
				int refundCost = baseCost;
				for(int i = 1; i < pointsBought[0]; i++) {
					refundCost = refundCost * 2;
				}
				if(skillPoints + refundCost <0) {
					return;
				}
				pointsBought[0]--;
				slider.setValue(min + pointsBought[0]);
				bar.setValue(newValue);
				valueLabel.setText(String.valueOf(newValue));
				skillPoints = skillPoints + refundCost;
				pointValue.setText("Evolution Points:" + skillPoints);
				if(pointsBought[0] > 0) {
					int nextRefund = baseCost;
					for(int i = 1; i < pointsBought[0]; i++) {
						nextRefund = nextRefund * 2;
					}
					hoverCost.setForeground(Color.RED);
					hoverCost.setText("Evolution Points:" + nextRefund);
				}
				else {
					hoverCost.setText(" ");
				}
			}
		});
		
		plusButton.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseEntered(java.awt.event.MouseEvent e) {
				int nextValue = slider.getValue() + step;
				if (nextValue <= max) {
					int nextCost = baseCost;
					for (int i = 0; i < pointsBought[0]; i++) {
						nextCost = nextCost * 2;
					}
					hoverCost.setForeground(new Color(80, 220, 120));
					hoverCost.setText("Cost (+): " + nextCost + " pts");
				}
			}
			@Override
			public void mouseExited(java.awt.event.MouseEvent e) {
				hoverCost.setText(" ");
			}
		});
		
		plusButton.addActionListener(e -> {
//			int newValue = slider.getValue() + step;
//			if(newValue > max) {
//				newValue = max;
//			}
//			slider.setValue(newValue);
			int newValue = slider.getValue() + step;
			int cost = baseCost;
			for(int i = 0; i < pointsBought[0]; i++) {
				cost = cost * 2;
			}
			if(cost > 0 && skillPoints >= cost && newValue <= max) {
				pointsBought[0]++;
				slider.setValue(newValue);
				bar.setValue(min + pointsBought[0]);
				valueLabel.setText(String.valueOf(newValue));
				skillPoints = skillPoints - cost;
				pointValue.setText("Evolution Points:" + skillPoints);
				if(newValue + step <= max) {
					int nextCost = baseCost;
					for (int i = 0; i < pointsBought[0]; i++) {
						nextCost = nextCost * 2;
					}
					hoverCost.setForeground(new Color(80, 220, 120));
					hoverCost.setText("Evolution Points:" + skillPoints);
				}
				else {
					hoverCost.setText(" ");
				}
			}
		});
		
		JPanel sliderRow = new JPanel(new BorderLayout(5,0));
		sliderRow.setBackground(new Color(28,43,46));
		sliderRow.add(minusButton,BorderLayout.WEST);
		sliderRow.add(plusButton,BorderLayout.EAST);
		sliderRow.add(bar,BorderLayout.CENTER);
	
		upgradeRow.add(labelRow, BorderLayout.NORTH);
		upgradeRow.add(sliderRow, BorderLayout.CENTER);
		
		upgradePanel.add(upgradeRow);
		upgradePanel.add(Box.createVerticalStrut(8));
		upgradeControls.add(bar);
		upgradeControls.add(minusButton);
		upgradeControls.add(plusButton);
		
		return slider;
	}
	private VirusWorld createWorldFromSettings() {
		return new VirusWorld(24, 24, strengthSlider.getValue(), healthSlider.getValue(), lifeTimeSlider.getValue(), replicationSlider.getValue(), 14, 1);
	}
	private void toggleSimulation() {
		if(timer.isRunning()) {
			timer.stop();
			int reward = world.getDestroyedCount() / 5;
			skillPoints = skillPoints + reward;
			pointValue.setText("Evolution Points:" + skillPoints);
			runButton.setText("Start");
			setUpgradeEnabled(true);
			statusLabel.setText("Terminated press start to try again");
		}
		else {
			world = createWorldFromSettings();
			runButton.setText("Terminate");
			setUpgradeEnabled(false);
			updateStatus();
			boardPanel.repaint();
			timer.start();
		}
	}
	private void finishSimulation(String message) {
		timer.stop();
		int reward = world.getDestroyedCount() / 5;
		if(world.allCellsDestroyed()) {
			reward = reward * 2;
		}
		skillPoints = skillPoints + reward;
		pointValue.setText("Evolution Points:" + skillPoints);
		runButton.setText("Start");
		setUpgradeEnabled(true);
		statusLabel.setText(message + "Press Start to restart");
	}
	private void setUpgradeEnabled(boolean enabled) {
		for(JComponent component : upgradeControls) {
			component.setEnabled(enabled);
		}
	}
//	@Override
	private JPanel createBoardPanel() {
		return new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				setBackground(Color.BLACK);
				super.paintComponent(g);
				if(world == null) {
					return;
				}
				Graphics2D g2 = (Graphics2D) g;
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				int cellWidth = getWidth() / world.getColumns();
				int cellHeight = getHeight() / world.getRows();
				int cellSize;
				if(cellWidth < cellHeight) {
					cellSize = cellWidth;
				}
				else {
					cellSize = cellHeight;
				}
				if(cellSize < 1) {
					cellSize = 1;
				}
				int gridWidth = world.getColumns() * cellSize;
				int gridHeight = world.getRows() * cellSize;
				int startX = (getWidth() - gridWidth) / 2;
				int startY = (getHeight() - gridHeight) / 2;

				for (int row = 0; row < world.getRows(); row++) {
					for (int column = 0;column < world.getColumns(); column++) {
						int x = startX + column * cellSize;
						int y = startY + row * cellSize;
						double health = world.getHostHealthAt(row, column);
						if (health == 0) {
							g2.setColor(new Color(24, 32, 35));
						}
						else if (health > world.getHostMaxHealth() * 0.66) {
							g2.setColor(new Color(55, 125, 91));
						}
						else if (health > world.getHostMaxHealth() * 0.33) {
							g2.setColor(new Color(126, 115, 65));
						}
						else {
							g2.setColor(new Color(139, 67, 61));
						}
						g2.fillRect(x, y, cellSize + 1, cellSize + 1);
						g2.setColor(new Color(20, 40, 37));
						g2.drawRect(x, y, cellSize, cellSize);

						if (world.hasVirusAt(row, column)) {
							int centerX = x + cellSize / 2;
							int centerY = y + cellSize / 2;
							int radius = Math.max(2, cellSize / 3);
							g2.setColor(new Color(255, 105, 105));

							for (int angle = 0; angle < 360; angle += 45) {
								double radians = Math.toRadians(angle);
								int x1 = centerX + (int)(7 * Math.cos(radians));
								int y1 = centerY + (int)(7 * Math.sin(radians));

								int x2 = centerX + (int)(13 * Math.cos(radians));
								int y2 = centerY + (int)(13 * Math.sin(radians));

								g2.drawLine(x1, y1, x2, y2);
							}
							g2.setColor(new Color(220, 55, 75));
							g2.fillOval(centerX - 8,centerY - 8,16,16);
							g2.setColor(Color.WHITE);
							g2.fillOval(centerX - 3,centerY - 3,6,6);
	            		}
	        		}
	    		}
			}
		};
	}
	private void updateStatus() { //update stats
		statusLabel.setText("Turn:" + world.getTurns() + " Viruses:" + world.getVirusCount() + " Cells destroyed:" + world.getDestroyedCount() + " Immunity:" + world.getImmunity());
	}
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() ->{
			JFrame frame = new JFrame("Virus"); //creates window
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //quit
			frame.setContentPane(new VirusSimulation()); //add simulation to window
			frame.pack(); //window size
			frame.setMinimumSize(new Dimension(800,500));
			frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
			frame.setLocationRelativeTo(null); //center window
			frame.setVisible(true); // shows window
		});
	}
}