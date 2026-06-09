package com.lightAnimetion.celestialBodies;

public class CelestialBodyElement {
	
	//天体直径
	private int diameter;
	
	//地球からの平均距離
	private int averageDistance;
	
	//近日点・近地点
	private int nearDistance;
	
	//遠日点・遠地点
	private int farDistance;
	
	
	/**
	 * 天体直径を取得する。
	 * @return 天体直径（km）
	 */
	public int getDiameter() {
		return diameter;
	}
	
	
	/**
	 * 天体直径を設定する。
	 * @param diameter 天体直径（km）
	 */
	public void setDiameter(int diameter) {
		this.diameter = diameter;
	}
	
	
	/**
	 * 地球からの平均距離を取得する。
	 * （この値が描画に利用される。）
	 * @return 地球からの平均距離（km）
	 */
	public int getAverageDistance() {
		return averageDistance;
	}
	
	
	/**
	 * 地球からの平均距離を設定する。
	 * （この値が描画に利用される。）
	 * @param averageDistance 地球からの平均距離（km）
	 */
	public void setAverageDistance(int averageDistance) {
		this.averageDistance = averageDistance;
	}
	
	
	/**
	 * 地球最接近時の距離を取得する。
	 * @return 最接近距離（km）
	 */
	public int getNearDistance() {
		return nearDistance;
	}
	
	
	/**
	 * 地球最接近時の距離を設定する。
	 * @param nearDistance 最接近距離（km）
	 */
	public void setNearDistance(int nearDistance) {
		this.nearDistance = nearDistance;
	}
	
	
	/**
	 * 地球最遠時の距離を取得する。
	 * @return 最遠時距離（km）
	 */
	public int getFarDistance() {
		return farDistance;
	}
	
	
	/**
	 * 地球最遠時の距離を設定する。
	 * @param farDistance 最遠時距離（km）
	 */
	public void setFarDistance(int farDistance) {
		this.farDistance = farDistance;
	}
}
