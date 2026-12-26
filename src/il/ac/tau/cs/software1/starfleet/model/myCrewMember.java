package il.ac.tau.cs.software1.starfleet.model;

public abstract class myCrewMember implements CrewMember {

	private int age;
	private int yearsInService;
	private String name;

	public myCrewMember(String name, int age, int yearsInService) {
		this.age = age;
		this.yearsInService = yearsInService;
		this.name = name;
	}

	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public int getAge() {
		return this.age;
	}

	@Override
	public int getYearsInService() {
		return this.yearsInService;
	}

	@Override
	public boolean equals(Object obj){
		if (this == obj) return true;
		if (!(obj instanceof myCrewMember)) return false;
		myCrewMember objCrewMember = (myCrewMember) obj;
		return this.name.equals(objCrewMember.getName());
	}

	@Override
	public int hashCode(){
		return this.name.hashCode();
	}

}
