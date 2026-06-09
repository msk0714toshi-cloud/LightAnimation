import java.awt.Canvas;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import com.lightAnimetion.celestialBodies.CelestialBody;
import com.lightAnimetion.celestialBodies.CelestialBodyElement;

public class AnimeCanvas extends Canvas implements Runnable {
	
	//更新間隔
	private int updateInterval = 50;
	
	private Thread t;
	private double x, dx, movingDistance, distanceX;
	private int collectionPosX;
	private int distanceFromEarth;
	private int w, h;
	private BufferedImage offimg;
	private Graphics2D offs;
	
	private CelestialBody earthPlanet;
	private CelestialBody celestialBody;
	private CelestialBody chandra;
	private CelestialBody moon;
	private CelestialBody mercury;
	private CelestialBody venus;
	private CelestialBody mars;
	private CelestialBody sun;
	
	private Image universe;
	private Image light;
	private Image earth;
	private Image celestialBodyImage;
	
	//地球のイメージの縦の長さ
	private int earth_length;
	//天体イメージの縦の長さ
	private int celestialBody_length;
	
	private boolean roundTripFlg;
	
	private boolean drawFlg;
	
	private long currentTime;
	private long preTime;
	private long diffTime[];
	private int diffTimeCount;
	private long collectionTime;
	
	private FloatControl ctrl;
	
	public AnimeCanvas(Container container) {
		w = container.getWidth();
		h = container.getHeight();
		
		diffTime = new long[51];
		
		x = w*0.1 - (int)(w*0.06)/2;
		
		//チャンドラオブジェクトの準備
		CelestialBodyElement chandraElement = new CelestialBodyElement();
		chandraElement.setDiameter(6000);	//人工衛星は小さすぎて見えないの
		chandraElement.setAverageDistance(140000);	//平均距離は遠日点としておく。
		chandraElement.setNearDistance(10000);	//近地点
		chandraElement.setFarDistance(140000);	//遠地点
		chandra = new CelestialBody(container, chandraElement);
		chandra.setCollectionOfImagePos(0);
		String chandraNote = "地球が卓球ボール程度（4cm）の場合、チャンドラの距離は3cm～44cm先。";
		chandra.setNote(chandraNote);
		
		//月オブジェクトの準備
		CelestialBodyElement moonElement = new CelestialBodyElement();
		moonElement.setDiameter(3475);
		moonElement.setAverageDistance(384400);
		moonElement.setNearDistance(356400);	//近地点
		moonElement.setFarDistance(406700);	//遠地点
		moon = new CelestialBody(container, moonElement);
		moon.setCollectionOfImagePos(0);
		String moonNote = "地球が卓球ボール程度（4cm）の場合、月の距離は1.12m～1.3m先。";
		moon.setNote(moonNote);
		
		//水星オブジェクトの準備
		CelestialBodyElement mercuryElement = new CelestialBodyElement();
		mercuryElement.setDiameter(4879);
		mercuryElement.setAverageDistance(82100000);
		mercuryElement.setNearDistance(82100000);		//近地点
		mercuryElement.setFarDistance(217100000);		//遠地点
		mercury = new CelestialBody(container, mercuryElement);
		mercury.setCollectionOfImagePos(0);
		String mercuryNote = "地球が卓球ボール程度（4cm）の場合、水星の距離は258m～682m先。";
		mercury.setNote(mercuryNote);
		
		//金星オブジェクトの準備
		CelestialBodyElement venusElement = new CelestialBodyElement();
		venusElement.setDiameter(12014);
		venusElement.setAverageDistance(39500000);
		venusElement.setNearDistance(39500000);		//近地点
		venusElement.setFarDistance(108200000);		//遠地点
		venus = new CelestialBody(container, venusElement);
		venus.setCollectionOfImagePos(0);
		String venusNote = "地球が卓球ボール程度（4cm）の場合、金星の距離は124m～340m先。";
		venus.setNote(venusNote);
		
		//火星オブジェクトの準備
		CelestialBodyElement marsElement = new CelestialBodyElement();
		marsElement.setDiameter(6779);
		marsElement.setAverageDistance(55800000);
		marsElement.setNearDistance(55800000);		//近地点
		marsElement.setFarDistance(400400000);		//遠地点
		mars = new CelestialBody(container, marsElement);
		mars.setCollectionOfImagePos(0);
		String marsNote = "地球が卓球ボール程度（4cm）の場合、火星の距離は175m～1,257m先。";
		mars.setNote(marsNote);
		
		//太陽オブジェクトの準備
		CelestialBodyElement sunElement = new CelestialBodyElement();
		sunElement.setDiameter(139270);		//大きすぎるため、実際の10分の1。
		sunElement.setAverageDistance(149597870);
		sunElement.setNearDistance(147083400);		//近日点
		sunElement.setFarDistance(152112000);		//遠日点
		sun = new CelestialBody(container, sunElement);
		sun.setCollectionOfImagePos(180);
		String sunNote = "地球のイメージに対する太陽の縮尺は、本来の1/10で描画している。\n";
		sunNote += "地球が卓球ボール程度（4cm）の場合、太陽は4.37m、距離は470m先。";
		sun.setNote(sunNote);
		
		try {
			universe = ImageIO.read(new File("media" + File.separator + "images" + File.separator + "Universe.png"));
			setLightImage("media" + File.separator + "images" + File.separator + "light1.png");
			
			CelestialBodyElement earthElement = new CelestialBodyElement();
			earthElement.setDiameter(12742);
			earthPlanet = new CelestialBody(container, earthElement);
			earth = earthPlanet.celestialBodyImage("media" + File.separator + "images" + File.separator + "Earth.png");
			earth_length = earth.getHeight(this);
			
			setCelestialBodyElement("Chandra", 100);
			setCelestialBodyImage("media" + File.separator + "images" + File.separator + "Chandra.png");
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		
		offimg = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
		offs = (Graphics2D)offimg.getGraphics();
		offs.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
							  RenderingHints.VALUE_ANTIALIAS_ON);
		offs.setBackground(Color.BLACK);
		
		Clip clip = createClip(new File("media\\sounds\\BGM1.wav"));
		ctrl = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
		setVolume(50);
		clip.loop(Clip.LOOP_CONTINUOUSLY);
		
		t = new Thread(this);
		t.start();
	}
	
	
	public void setVolume(int volume) {
		ctrl.setValue((float)Math.log10((float)volume/100)*20);
	}
	
	
	public void paint(Graphics g) {
		g.drawImage(offimg, 0, 0, null);
	}
	
	
	public void update(Graphics g) {
		paint(g);
	}
	
	
	public void setLightImage(String fileName) throws IOException {
		light = ImageIO.read(new File(fileName)).getScaledInstance((int)(w*0.06), (int)(h*0.03), Image.SCALE_AREA_AVERAGING);
	}
	
	
	public void setObjectImage(String fileName) throws IOException {
		light = ImageIO.read(new File(fileName)).getScaledInstance((int)(w*0.05), (int)(h*0.05), Image.SCALE_AREA_AVERAGING);
	}
	
	
	public void setCelestialBodyElement(String celestial, double percent) {
		switch(celestial) {
		case "Chandra":
			celestialBody = chandra;
			break;
		case "Moon":
			celestialBody = moon;
			break;
		case "Mercury":
			celestialBody = mercury;
			break;
		case "Venus":
			celestialBody = venus;
			break;
		case "Mars":
			celestialBody = mars;
			break;
		case "Sun":
			celestialBody = sun;
			break;
		}
		
		celestialBody.setRatioC(percent);
		celestialBody.calcOneWayLightTime(percent);
		
		x = w*0.1 - (int)(w*0.06)/2;
		
		movingDistance = 0;
		dx = celestialBody.moveX(updateInterval, collectionTime);
		distanceX = celestialBody.distanceX(updateInterval, collectionTime);
		collectionPosX = celestialBody.getCollectionOfImagePos();
		distanceFromEarth = celestialBody.getCelestialBodyElement().getAverageDistance();
		
		//地球からの距離が10,000,000km以上の場合、総移動距離を描画する。
//		if(distanceFromEarth >= 10000000) {
		if(dx <= 5) {
		drawFlg = true;
		}
		else {
			drawFlg = false;
		}
	}
	
	
	public void setCelestialBodyElement2(String celestial, double percent) {
		switch(celestial) {
		case "Chandra":
			celestialBody = chandra;
			break;
		case "Moon":
			celestialBody = moon;
			break;
		case "Mercury":
			celestialBody = mercury;
			break;
		case "Venus":
			celestialBody = venus;
			break;
		case "Mars":
			celestialBody = mars;
			break;
		case "Sun":
			celestialBody = sun;
			break;
		}
		
		celestialBody.setRatioC(percent);
		celestialBody.calcOneWayLightTime(percent);
		
//		x = w*0.1 - (int)(w*0.06)/2;
		
//		movingDistance = 0;
		dx = celestialBody.moveX(updateInterval, collectionTime);
		distanceX = celestialBody.distanceX(updateInterval, collectionTime);
		collectionPosX = celestialBody.getCollectionOfImagePos();
		distanceFromEarth = celestialBody.getCelestialBodyElement().getAverageDistance();
		
		if(dx <= 5) {
		drawFlg = true;
		}
		else {
			drawFlg = false;
		}
	}
	
	
	public void setCelestialBodyImage(String fileName) throws IOException {
		celestialBodyImage = celestialBody.celestialBodyImage(fileName);
		celestialBody_length = celestialBodyImage.getHeight(this);
	}
	
	
	@Override
	public void run() {
		while(t != null) {
			try {
				//51未満なのは、初回の処理時間（diffTimeCount=0のとき）が特別遅いので、
				//1 <= diffTimeCount <= 50の50回で平均時間を取得するため。
				if(diffTimeCount < 51) {
					preTime = System.currentTimeMillis();
					
					//50回の平均処理時間が計算されるまで光イメージを動かさない。
					dx = 0;
				}
				
				Thread.sleep(updateInterval);
				offs.clearRect(0, 0, w, h);
				
				offs.drawImage(universe, 0, -100, w, h, null);
				offs.drawImage(earth, (int)(w*0.1) - earth_length, (int)(h*0.75) - earth_length, null);
				offs.drawImage(celestialBodyImage, (int)(w*0.9) - collectionPosX, (int)(h*0.75) - earth_length/2 - celestialBody_length/2, null);
				offs.drawLine((int)(w*0.1), (int)(h*0.75), (int)(w*0.9), (int)(h*0.75));
				offs.drawLine((int)(w*0.1), (int)(h*0.75) - (int)(h*0.02), (int)(w*0.1), (int)(h*0.75) + (int)(h*0.02));
				offs.drawLine((int)(w*0.9), (int)(h*0.75) - (int)(h*0.02), (int)(w*0.9), (int)(h*0.75) + (int)(h*0.02));
				offs.drawImage(light, (int)x, (int)(h*0.75) - earth_length/2 - (int)(h*0.03)/2, null);
				offs.drawString(distanceFromEarth + "km", (int)(w*0.9), (int)(h*0.78));
				if(drawFlg) {
					offs.setColor(Color.RED);
					offs.drawString((int)movingDistance + "km", (int)x + (int)(w*0.06)/2, (int)(h*0.75) - earth_length/2 - (int)(h*0.03)/2);
					offs.setColor(Color.WHITE);
				}
				offs.drawString("One-way light time  " + celestialBody.oneWayLightTime(), (int)(w*0.1), (int)(h*0.80));
				offs.drawString("Perigee(Perihelion)  " + celestialBody.getCelestialBodyElement().getNearDistance() + "km   "
									+ "Apogee(Aphelion)  " + celestialBody.getCelestialBodyElement().getFarDistance() + "km", (int)(w*0.1), (int)(h*0.825));
				if(celestialBody.getNote() != null) {
					offs.drawString(celestialBody.getNote(), (int)(w*0.1),  (int)(h*0.85));
				}
				
				if(roundTripFlg) {
					x += dx;
					movingDistance = movingDistance + distanceX;
					
					if(x >= w*0.9 - (int)(w*0.06)/2) {
						x = w*0.9 - (int)(w*0.06)/2;
						movingDistance = celestialBody.getCelestialBodyElement().getAverageDistance();
						roundTripFlg = false;
					}
				}
				else {
					x -= dx;
					movingDistance = movingDistance - distanceX;
					
					if(x <= w*0.1 - (int)(w*0.06)/2) {
						x = w*0.1 - (int)(w*0.06)/2;
						movingDistance = 0;
						roundTripFlg = true;
					}
				}
				
				if(diffTimeCount < 51) {
					Font defaultFont = offs.getFont();
					offs.setFont(new Font("ＭＳ 明朝", Font.BOLD, 48));
					offs.setColor(Color.RED);
					drawStringCenter(offs, "移動係数測定中", w/2, h/2);
					offs.setColor(Color.WHITE);
					offs.setFont(defaultFont);
					
					currentTime = System.currentTimeMillis();
					diffTime[diffTimeCount] = currentTime - preTime - updateInterval;
					diffTimeCount++;
				}
				else if(diffTimeCount == 51) {
					long allDiffTime = 0;
					
					for(int i = 1; i < 51; i++) {
						allDiffTime += diffTime[i];
					}
					
					collectionTime = allDiffTime/50;
					setCelestialBodyElement("Chandra", 100);
					
					diffTimeCount++;
				}
				
				repaint();
			}
			catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	
	/**
	 * 【参考】https://techhot.hatenablog.com/entry/drawstringcentermiddle_1
	 * @param g
	 * @param text 表示文字
	 * @param x 中央X座標
	 * @param y 中央Y座標
	 */
	public void drawStringCenter(Graphics2D g, String text, int x, int y) {
		FontMetrics fm = g.getFontMetrics();
		Rectangle rectText = fm.getStringBounds(text, g).getBounds();
		x = x - rectText.width/2;
		y = y - rectText.height/2 + fm.getMaxAscent();
		
		g.drawString(text, x, y);
	}
	
	
	public Clip createClip(File path) {
		//指定されたURLのオーディオ入力ストリームを取得
		try (AudioInputStream ais = AudioSystem.getAudioInputStream(path)) {
			//ファイルの形式取得
			AudioFormat af = ais.getFormat();
			
			//単一のオーディオ形式を含む指定した情報からデータラインの情報オブジェクトを構築
			DataLine.Info dataLine = new DataLine.Info(Clip.class,af);
			
			//指定された Line.Info オブジェクトの記述に一致するラインを取得
			Clip c = (Clip)AudioSystem.getLine(dataLine);
			
			//再生準備完了
			c.open(ais);
			
			return c;
		}
		catch (MalformedURLException e) {
			e.printStackTrace();
		}
		catch (UnsupportedAudioFileException e) {
			e.printStackTrace();
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		catch (LineUnavailableException e) {
			e.printStackTrace();
		}
		
		return null;
	}
}

