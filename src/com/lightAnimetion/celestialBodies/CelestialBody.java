package com.lightAnimetion.celestialBodies;

import java.awt.Container;
import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

/**
 * 天体の基本情報を保持するクラス
 * 
 * @author toshihiro
 *
 */
public class CelestialBody {
	
	//光速（km/s）
	private final double C = 299792.458;
	
	//地球の直径を基準値とする。
	private final int STANDARDVALUE = 12742;
	
	//天体の画面に対するスケール
	private final double SCALE = 0.15;
	
	private Container container;
	
	private CelestialBodyElement element;
	
	//画像位置補正係数
	private int collectionOfImagePos;
	
	//注釈
	private String note;
	
	private String oneWayLightTime;
	
	private double ratioC;
	
	
	/**
	 * 天体を設定するコンストラクタ
	 * @param container
	 */
	public CelestialBody(Container container, CelestialBodyElement element) {
		this.container = container;
		this.element = element;
		
		calcOneWayLightTime(100);
	}
	
	
	public void calcOneWayLightTime(double raitoC) {
		int hour = (int)(element.getAverageDistance()/C)/3600;
		String strHour = "00" + hour;
		strHour = strHour.substring(strHour.length() - 2);
		int min = ((int)(element.getAverageDistance()/C)%3600)/60;
		String strMin = "00" + min;
		strMin = strMin.substring(strMin.length() - 2);
		int sec = (int)(element.getAverageDistance()/C)%60;
		String strSec = "00" + sec;
		strSec = strSec.substring(strSec.length() - 2);
		double frac = element.getAverageDistance()/C - (3600*hour + 60*min + sec);
		String strFrac = String.valueOf(frac);
		if(!strFrac.equals("0.0")) {
			strFrac = strFrac.substring(2, 4);
		}
		oneWayLightTime = strHour + ":" + strMin + ":" + strSec + "." + strFrac;
		
		hour = (int)(element.getAverageDistance()/(C*raitoC/100))/3600;
		if(hour < 24) {
			strHour = "00" + hour;
			strHour = strHour.substring(strHour.length() - 2);
			min = ((int)(element.getAverageDistance()/(C*raitoC/100))%3600)/60;
			strMin = "00" + min;
			strMin = strMin.substring(strMin.length() - 2);
			sec = (int)(element.getAverageDistance()/(C*raitoC/100))%60;
			strSec = "00" + sec;
			strSec = strSec.substring(strSec.length() - 2);
			frac = element.getAverageDistance()/(C*raitoC/100) - (3600*hour + 60*min + sec);
			strFrac = String.valueOf(frac);
			if(!strFrac.equals("0.0")) {
				strFrac = strFrac.substring(2, 4);
			}
			oneWayLightTime += "(Case of input speed ratio : " + strHour + ":" + strMin + ":" + strSec + "." + strFrac + ")";
		}
		else {
			int day = (int)(element.getAverageDistance()/(C*raitoC/100))/(3600*24);
			oneWayLightTime += "(Case of input speed ratio : " + day + " days)";
		}
	}
	
	
	public CelestialBodyElement getCelestialBodyElement() {
		return element;
	}
	
	
	/**
	 * 更新間隔に対する画面上のX軸方向の移動距離を返すメソッド
	 * @param updateInterval 画面更新間隔
	 * @return 画面上のX軸方向の移動距離（pixel）
	 */
	public double moveX(int updateInterval, long collectionTime) {
		return container.getWidth()*0.8/(element.getAverageDistance()/(C*ratioC))/1000*(updateInterval + collectionTime);
	}
	
	
	/**
	 * 更新間隔に対する実際の移動距離を返すメソッド
	 * @param updateInterval 画面更新間隔
	 * @return 実際の移動距離（km）
	 */
	public double distanceX(int updateInterval, long collectionTime) {
		return (C*ratioC)*(updateInterval + collectionTime)/1000;
	}
	
	
	public String oneWayLightTime() {
		return oneWayLightTime;
	}
	
	
	/**
	 * 天体画像を設定する。制限として、画像のサイズは正方形が前提。
	 * @param file 天体画像のファイルパス
	 * @return 
	 * @throws IOException
	 */
	public Image celestialBodyImage(String file) throws IOException {
		Image celestialBodyImage = ImageIO.read(new File(file));
		
		//イメージはウィンドウの経てサイズに対して地球基準で15%とする。
		int length = (int)(container.getHeight()*SCALE*element.getDiameter()/STANDARDVALUE);
		
		return celestialBodyImage.getScaledInstance(length, length, Image.SCALE_AREA_AVERAGING);
	}
	
	
	/**
	 * 画像の位置補正係数を取得するアクセサメソッド
	 * @return
	 */
	public int getCollectionOfImagePos() {
		return collectionOfImagePos;
	}
	
	
	/**
	 * 画像の位置補正係数を設定するアクセサメソッド
	 * 太陽画像はフレアで表面がぼけているため。
	 * @param collectionOfImagePos
	 */
	public void setCollectionOfImagePos(int collectionOfImagePos) {
		this.collectionOfImagePos = collectionOfImagePos;
	}
	
	
	public String getNote() {
		return note;
	}
	
	
	public void setNote(String note) {
		this.note = note;
	}
	
	
	public void setRatioC(double ratioC) {
		this.ratioC = ratioC/100;
	}
	
	
	public double getRatioC() {
		return ratioC;
	}
}
