import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;

import javax.swing.JFrame;

public class LightAnimation extends JFrame {
	
	
	public static void main(String[] args) {
		LightAnimation mainFrame = new LightAnimation();
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setVisible(true);
	}
	
	
	public LightAnimation() {
		this.setTitle("NASAのまねっこピーナッツ");
		
		//タスクトレイを除いたウインドウサイズ設定
		GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
		Rectangle desktopBounds = env.getMaximumWindowBounds();
		this.setSize(new Dimension(desktopBounds.width, desktopBounds.height));
		this.setLayout(new BorderLayout());
		
		AnimeCanvas canvas = new AnimeCanvas(this);
		this.add(canvas, BorderLayout.CENTER);
		
		SettingPanel setting = new SettingPanel(canvas);
		this.add(setting, BorderLayout.NORTH);
	}
}
