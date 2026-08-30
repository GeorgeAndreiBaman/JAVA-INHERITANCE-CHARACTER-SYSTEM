package Inheritance;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("              FOR WARRIOR              ");
		System.out.print("Enter Name: ");
		String wName = input.nextLine();
		
		System.out.print("Enter Level: ");
		int wLevel = input.nextInt();
		
		System.out.print("Enter Health: ");
		int wHealth = input.nextInt();
		
		System.out.print("Enter Strength: ");
		int strength = input.nextInt();
		
		System.out.print("Enter armor: ");
		int armor = input.nextInt();
		input.nextLine();
		
		System.out.println();
		
		System.out.println("              FOR MAGE              ");
		System.out.print("Enter Name: ");
		String mName = input.nextLine();
		
		System.out.print("Enter Level: ");
		int mLevel = input.nextInt();
		
		System.out.print("Enter Health: ");
		int mHealth = input.nextInt();
		
		System.out.print("Enter Magic Power: ");
		int magicPower = input.nextInt();
		
		System.out.print("Enter Mana: ");
		int mana = input.nextInt();
		input.nextLine();
		
		System.out.println();
		
		System.out.println("              FOR ARCHER              ");
		System.out.print("Enter Name: ");
		String aName = input.nextLine();
		
		System.out.print("Enter Level: ");
		int aLevel = input.nextInt();
		
		System.out.print("Enter Health: ");
		int aHealth = input.nextInt();
		
		System.out.print("Enter Agility: ");
		int agility = input.nextInt();
		
		System.out.print("Enter Arrows: ");
		int arrows = input.nextInt();
		
		Warrior w = new Warrior(wName, wLevel, wHealth, strength, armor);
		Mage m = new Mage(mName, mLevel, mHealth, magicPower, mana);
		Archer a = new Archer(aName, aLevel, aHealth, agility, arrows);
		
		System.out.println("              CHARACTER INFORMATION              ");
		System.out.println();
		w.displayInfo();
		w.attack();
		
		System.out.println();
		m.displayInfo();
		m.attack();
		
		System.out.println();
		a.displayInfo();
		a.attack();
		
		input.close();
		}
}
