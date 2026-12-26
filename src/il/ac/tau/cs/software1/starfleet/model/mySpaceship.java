package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class mySpaceship implements Spaceship {
	protected String name;
	protected int commissionYear;
	protected float maximalSpeed;
	protected Set<? extends CrewMember> crewMembers;
	private final static int FIRE_POWER_BASE = 10;

	public mySpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
		this.name = name;
		this.commissionYear = commissionYear;
		this.maximalSpeed = maximalSpeed;
		this.crewMembers = crewMembers;
	}

	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public int getCommissionYear() {
		return this.commissionYear;
	}

	@Override
	public float getMaximalSpeed() {
		return this.maximalSpeed;
	}

	@Override
	public int getFirePower() {
		return FIRE_POWER_BASE;
	}

	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		return this.crewMembers;
	}

	@Override
	public boolean equals(Object obj){
		if (this == obj) return true;
		if (!(obj instanceof mySpaceship)) return false;
		mySpaceship objSpaceship = (mySpaceship) obj;
		return this.name.equals(objSpaceship.getName());
	}

	@Override
	public int hashCode(){
		return this.name.hashCode();
	}

	@Override
	public String toString(){
		String line = getClass().getSimpleName() + "\n\tName=" + this.getName() + "\n\tCommissionYear=" + this.getCommissionYear() + "\n\tMaximalSpeed=" + this.getMaximalSpeed() + "\n\tFirePower=" + this.getFirePower() +  "\n\tCrewMembers=" + this.getCrewMembers().size() + "\n\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
		return line;
	}

}


