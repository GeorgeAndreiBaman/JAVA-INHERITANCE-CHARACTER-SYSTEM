package Inheritance;

public class Warrior extends Character{
	
	int strength;
	int armor;
	
	Warrior(String name, int level, int health, int strength, int armor){
		super(name, level, health);
		this.strength = strength;
		this.armor = armor;
	}
	
	@Override
	void displayInfo(){
		super.displayInfo();
		System.out.println("Strength: " + strength);
		System.out.println("Armor: " + armor);
	}
	
	@Override
	void attack() {
		int power = (strength + armor ) * level;
		System.out.println("Power: " + power);
		
		if(power >= 5000) {
			System.out.println("Status: GOD LEVEL");
		}
		else if(power >=3000) {
			System.out.println("Status: SEMI GOD LEVEL");
		}
		else {
			System.out.println("Status: AVERAGE LEVEL");
		}
		
	}
}
