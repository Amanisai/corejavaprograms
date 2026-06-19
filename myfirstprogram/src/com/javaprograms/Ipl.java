package com.javaprograms;

public class Ipl {
	
	static int playerId;
	static String playerName;
	
	static void Show (int playerID, String playerName){
		
		playerId=playerID;
		
		playerName = playerName;
		
		System.out.println(playerId);
		System.out.println(playerName);
		
	}

	public static void main(String[] args) {
		
		Show(18,"Virat Kohili");
		Show(7,"MSD");
	}

}
