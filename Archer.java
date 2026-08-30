	package Inheritance;
	
	public class Archer extends Character{
	
		int agility;
		int arrows;
		
		Archer(String name, int level, int health, int agility, int arrows){
			super(name, level, health);
			this.agility = agility;
			this.arrows = arrows;
		}
		
		@Override
		void displayInfo(){
			super.displayInfo();
			System.out.println("Agility: " + agility);
			System.out.println("Arrows: " + arrows);
		}
		
		@Override
		void attack() {
			int power = (agility + arrows ) + level;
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
