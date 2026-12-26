package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myBattleShip extends mySpaceship {

	protected List<Weapon> weapons;

	// You may change the type of the parameter crewMembers to Set<? extends CrewMember>
	public myBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.weapons = weapons;
	}

	protected int getWeaponsCost(){
		int sum = 0;
		for(Weapon w: weapons) sum += w.getAnnualMaintenanceCost();
		return sum;
	}

	@Override
	public int getFirePower() {
		int sum = 0;
		for(Weapon w: weapons) sum += w.getFirePower();
		return super.getFirePower() + sum;
	}

	// The weapons that are installed on the ship
	public List<Weapon> getWeapon() {
		return weapons;
	}

	@Override
	public String toString(){
		String line = super.toString();
		return line + "\n\tWeaponArray=" + this.getWeapon().toString();
	}
}
