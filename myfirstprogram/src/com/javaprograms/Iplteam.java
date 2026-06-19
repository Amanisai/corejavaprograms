package com.javaprograms;

public class Iplteam {

	static String iplTeam = "RCB";
	static String teamcaptain = "Rajatpatidar";

	int playerId;
	String playerName;

	public static void main(String[] args) {

		Iplteam pId = new Iplteam();

		System.out.println("-------------------------------------");

		pId.playerId = 18;
		pId.playerName = "virat kohli";

		System.out.println(pId.playerId);
		System.out.println(pId.playerName);

		System.out.println("Team Name :" + iplTeam);
		System.out.println("Team Captain :" + teamcaptain);
		System.out.println("-------------------------------------");


		pId.playerId = 34;
		pId.playerName = "kurnal Pandya";

		System.out.println(pId.playerId);
		System.out.println(pId.playerName);

		System.out.println("Team Name :" + iplTeam);
		System.out.println("Team Captain :" + teamcaptain);
		System.out.println("-------------------------------------");
		

		pId.playerId = 12;
		pId.playerName = "Bhuvaneshwar Kumar";

		System.out.println(pId.playerId);
		System.out.println(pId.playerName);

		System.out.println("Team Name :" + iplTeam);
		System.out.println("Team Captain :" + teamcaptain);
		System.out.println("-------------------------------------");

	}

}
