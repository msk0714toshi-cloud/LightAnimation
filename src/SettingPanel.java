import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;

import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class SettingPanel extends JPanel implements ActionListener, KeyListener, ChangeListener {
	
	private AnimeCanvas canvas;
	private JTextField speedField;
	private JLabel showLabel;
	private String selectedCelestialBody = "Chandra";
	
	
	public SettingPanel(AnimeCanvas canvas) {
		this.canvas = canvas;
		
		JPanel celestialPanel1 = new JPanel(new GridLayout(1, 1));
		JLabel celestialLabel = new JLabel("Selestialbody type");
		celestialPanel1.add(celestialLabel);
		this.add(celestialPanel1);
		
		JRadioButton chandraRB = new JRadioButton("Chandra", true);
		chandraRB.addActionListener(this);
		JRadioButton moonRB = new JRadioButton("Moon");
		moonRB.addActionListener(this);
		JRadioButton ｍercuryRB = new JRadioButton("Mercury");
		ｍercuryRB.addActionListener(this);
		JRadioButton venusRB = new JRadioButton("Venus");
		venusRB.addActionListener(this);
		JRadioButton marsRB = new JRadioButton("Mars");
		marsRB.addActionListener(this);
		JRadioButton sunRB = new JRadioButton("Sun");
		sunRB.addActionListener(this);
		
		ButtonGroup selestialGroup = new ButtonGroup();
		selestialGroup.add(chandraRB);
		selestialGroup.add(moonRB);
		selestialGroup.add(ｍercuryRB);
		selestialGroup.add(venusRB);
		selestialGroup.add(marsRB);
		selestialGroup.add(sunRB);
		
		JPanel celestialPanel2 = new JPanel(new GridLayout(2, 3));
		celestialPanel2.add(chandraRB);
		celestialPanel2.add(moonRB);
		celestialPanel2.add(ｍercuryRB);
		celestialPanel2.add(venusRB);
		celestialPanel2.add(marsRB);
		celestialPanel2.add(sunRB);
		this.add(celestialPanel2);
		
		JPanel speedPanel1 = new JPanel(new GridLayout(2, 1));
		JLabel speedLabel1 = new JLabel("Percent of the speed ");
		speedPanel1.add(speedLabel1);
		JLabel speedLabel2 = new JLabel("of light");
		speedPanel1.add(speedLabel2);
		this.add(speedPanel1);
		JPanel speedPanel2 = new JPanel(new GridLayout(2, 1));
		JPanel speedPanel3 = new JPanel(new GridLayout(1, 2));
		speedField = new JTextField("100.000");
		speedField.addKeyListener(this);
		speedField.setHorizontalAlignment(JTextField.RIGHT);
		speedPanel3.add(speedField);
		JLabel inputSpeedLabel = new JLabel("% (Enter to confirm)");
		speedPanel3.add(inputSpeedLabel);
		speedPanel2.add(speedPanel3);
		showLabel = new JLabel("= 299792.458 km/s (1079252848.8 km/h)");
		showLabel.setHorizontalAlignment(JLabel.RIGHT);
		speedPanel2.add(showLabel);
		this.add(speedPanel2);
		
		JPanel lightPanel1 = new JPanel(new GridLayout(1, 1));
		JLabel lightLabel = new JLabel("Light color");
		lightPanel1.add(lightLabel);
		this.add(lightPanel1);
		
		JRadioButton redRB = new JRadioButton("Red light");
		redRB.addActionListener(this);
		JRadioButton blueRB = new JRadioButton("Blue light");
		blueRB.addActionListener(this);
		JRadioButton yellowRB = new JRadioButton("Yellow light", true);
		yellowRB.addActionListener(this);
		JRadioButton shipRB = new JRadioButton("Space ship");
		shipRB.addActionListener(this);
		
		ButtonGroup lightGroup = new ButtonGroup();
		lightGroup.add(redRB);
		lightGroup.add(blueRB);
		lightGroup.add(yellowRB);
		lightGroup.add(shipRB);
		
		JPanel lightPanel2 = new JPanel(new GridLayout(2, 2));
		lightPanel2.add(redRB);
		lightPanel2.add(blueRB);
		lightPanel2.add(yellowRB);
		lightPanel2.add(shipRB);
		this.add(lightPanel2);
		
		JPanel soundPanel = new JPanel(new GridLayout(2, 1));
		JLabel soundLabel = new JLabel("BGM volume");
		soundLabel.setHorizontalAlignment(JLabel.CENTER);
		soundPanel.add(soundLabel);
		JSlider slider = new JSlider();
		slider.setMajorTickSpacing(10);
		slider.setMinorTickSpacing(2);
		slider.setPaintTicks(true);
		slider.addChangeListener(this);
		soundPanel.add(slider);
		this.add(soundPanel);
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals("Yellow light")) {
			try {
				canvas.setLightImage("media" + File.separator + "images" + File.separator + "light1.png");
			}
			catch(IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Blue light")) {
			try {
				canvas.setLightImage("media" + File.separator + "images" + File.separator + "light2.png");
			}
			catch(IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Red light")) {
			try {
				canvas.setLightImage("media" + File.separator + "images" + File.separator + "light3.png");
			}
			catch(IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Space ship")) {
			try {
				canvas.setObjectImage("media" + File.separator + "images" + File.separator + "Spaceship.png");
			}
			catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Chandra")) {
			selectedCelestialBody = "Chandra";
			canvas.setCelestialBodyElement("Chandra", Double.valueOf(speedField.getText()));
			try {
				canvas.setCelestialBodyImage("media" + File.separator + "images" + File.separator + "Chandra.png");
			}
			catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Moon")) {
			selectedCelestialBody = "Moon";
			canvas.setCelestialBodyElement("Moon", Double.valueOf(speedField.getText()));
			try {
				canvas.setCelestialBodyImage("media" + File.separator + "images" + File.separator + "Moon.png");
			}
			catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Mercury")) {
			selectedCelestialBody = "Mercury";
			canvas.setCelestialBodyElement("Mercury", Double.valueOf(speedField.getText()));
			try {
				canvas.setCelestialBodyImage("media" + File.separator + "images" + File.separator + "Mercury.png");
			}
			catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Venus")) {
			selectedCelestialBody = "Venus";
			canvas.setCelestialBodyElement("Venus", Double.valueOf(speedField.getText()));
			try {
				canvas.setCelestialBodyImage("media" + File.separator + "images" + File.separator + "Venus.png");
			}
			catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Mars")) {
			selectedCelestialBody = "Mars";
			canvas.setCelestialBodyElement("Mars", Double.valueOf(speedField.getText()));
			try {
				canvas.setCelestialBodyImage("media" + File.separator + "images" + File.separator + "Mars.png");
			}
			catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		else if(e.getActionCommand().equals("Sun")) {
			selectedCelestialBody = "Sun";
			canvas.setCelestialBodyElement("Sun", Double.valueOf(speedField.getText()));
			try {
				canvas.setCelestialBodyImage("media" + File.separator + "images" + File.separator + "Sun.png");
			}
			catch (IOException e1) {
				e1.printStackTrace();
			}
		}
	}


	@Override
	public void keyTyped(KeyEvent e) {
	}


	@Override
	public void keyPressed(KeyEvent e) {
	}


	@Override
	public void keyReleased(KeyEvent e) {
		int keyCode = e.getKeyCode();
		
		if(keyCode == KeyEvent.VK_ENTER) {
			try {
				double raitoC = Double.valueOf(speedField.getText());
				if(raitoC < 0 || raitoC > 100) {
					JOptionPane.showMessageDialog(null, "Input number.\n 0 <= x <= 100.000000000");
				}
				else {
					DecimalFormat decimal = new DecimalFormat("#,###.###");
					showLabel.setText("= " + decimal.format(299792.458*raitoC/100) + " km/s " + "(" + decimal.format(299792.458*3600*raitoC/100) + " km/h)");
					canvas.setCelestialBodyElement2(selectedCelestialBody, raitoC);
				}
			}
			catch(NumberFormatException e1) {
				JOptionPane.showMessageDialog(null, "Input number.\n 0 <= x <= 100.000000000");
			}
		}
	}
	
	
	@Override
	public void stateChanged(ChangeEvent e) {
		JSlider slider = (JSlider)e.getSource();
		int fps = (int)slider.getValue();
		canvas.setVolume(fps);
	}
}
