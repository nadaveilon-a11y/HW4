package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<String> list = new ArrayList<>();
		List<Spaceship> fleetCopy = new ArrayList<>(fleet);
		Collections.sort(fleetCopy, (a, b) -> {
			int check = Integer.compare(b.getFirePower(), a.getFirePower());
			if (check!=0) return check;
			check = Integer.compare(b.getCommissionYear(), a.getCommissionYear());
			if (check!=0) return check;
			check = a.getName().compareTo(b.getName());
			return check;});
		for(Spaceship s: fleetCopy) list.add(s.toString());
		return list;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> map = new HashMap<>();
		for(Spaceship s: fleet){
			int num = map.getOrDefault(s.getClass().getSimpleName(), 0);
			map.put(s.getClass().getSimpleName(), num + 1);
		}
		return map;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int sum = 0;
		for(Spaceship s: fleet) sum += s.getAnnualMaintenanceCost();
		return sum;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> set = new HashSet<>();
		for(Spaceship s: fleet){
			if (s instanceof myBattleShip){
				myBattleShip sBattleShip = (myBattleShip) s;
				for (Weapon w: sBattleShip.getWeapon()) set.add(w.getName());
			}
		}
		return set;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return ((float) sumOfAges) / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> map = new HashMap<>();
		for (Spaceship ship : fleet) {
			List<Officer> officers = new ArrayList<>();
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					officers.add((Officer) crewMember);
				}
			}
			if (!officers.isEmpty()){
				Collections.sort(officers, (a, b) -> b.getRank().compareTo(a.getRank()));
				map.put(officers.getFirst(), ship);
			}
		}
		return map;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> map = new HashMap<>();
		List<Map.Entry<OfficerRank, Integer>> list = new ArrayList<>();
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					Officer officerCrewMember = (Officer) crewMember;
					int num = map.getOrDefault(officerCrewMember.getRank(), 0);
					map.put(officerCrewMember.getRank(), num + 1);
				}
			}
		}
		for (Map.Entry<OfficerRank, Integer> ent: map.entrySet()){
			list.add(ent);
		}
		Collections.sort(list, (a, b) -> {
			int check = Integer.compare(a.getValue(), b.getValue());
			if (check != 0) return check;
			return a.getKey().compareTo(b.getKey());
		});		
		return list;
	}

}
