package Inheritance;

public class Character {

	String name;
	int level;
	int health;
	
	Character(String name, int level, int health){
		this.name = name;
		this.level = level;
		this.health = health;
	}
	
	void displayInfo() {
		System.out.println("Name: " + name);
		System.out.println("Level: " + level);
		System.out.println("Health: " + health);
		}
		
	void attack() {
		}

	
}
