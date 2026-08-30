package Inheritance;

public class Mage extends Character{

	int magicPower;
	int mana;
	
	Mage(String name, int level, int health, int magicPower, int mana){
		super(name, level, health);
		this.magicPower = magicPower;
		this.mana = mana;
	}
	
	@Override
	void displayInfo(){
		super.displayInfo();
		System.out.println("Magic power: " + magicPower);
		System.out.println("Mana: " + mana);
	}
	
	@Override
	void attack() {
		int power = (magicPower + mana) * level;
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
