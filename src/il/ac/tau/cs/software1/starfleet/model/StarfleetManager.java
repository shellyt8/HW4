package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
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
		// TODO (Question 4): implement
		List<Spaceship> ships = new ArrayList<>(fleet);
		Collections.sort(ships, new ShipComparator());

		List<String> descriptions = new ArrayList<>();
		for (Spaceship ship : ships) {
			descriptions.add(ship.toString());
		}
		return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		// TODO (Question 5): implement
		Map<String, Integer> counts = new HashMap<>();
		for (Spaceship ship : fleet) {
			String className = ship.getClass().getSimpleName();
			if (counts.containsKey(className)) {
				int currentCount = counts.get(className);
				counts.put(className, currentCount + 1);
			}
			else {
				counts.put(className, 1);
			}
		}
		return counts;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		// TODO (Question 6): implement
		int sum = 0;
		for (Spaceship ship : fleet) {
			sum += ship.getAnnualMaintenanceCost();
		}
		return sum;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		// TODO (Question 7): implement
		Set<String> weaponNames = new HashSet<>();
		for (Spaceship ship : fleet) {
			if (ship instanceof myAbstractBattleship) {
				myAbstractBattleship battleship = (myAbstractBattleship) ship;
				for (Weapon weapon : battleship.getWeapon()) {
					weaponNames.add(weapon.getName());
				}
			}
		}
		return weaponNames;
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
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		// TODO (Question 8): implement
		Map<Officer, Spaceship> result = new HashMap<>();
		for(Spaceship ship : fleet) {
			Officer highestOfficer = null;
			for (CrewMember member : ship.getCrewMembers()) {
				if (member instanceof Officer) {
					Officer officer = (Officer) member;
					if (highestOfficer == null || officer.getRank().compareTo(highestOfficer.getRank()) > 0) {
						highestOfficer = officer;
					}
				}
			}
			if (highestOfficer != null) {
				result.put(highestOfficer, ship);
			}
		}
		return result;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		// TODO (Question 9): implement
		Map<OfficerRank, Integer> rankCounts = new HashMap<>();
		for (Spaceship ship : fleet) {
			for (CrewMember member : ship.getCrewMembers()) {
				if (member instanceof Officer) {
					Officer officer = (Officer) member;
					OfficerRank rank = officer.getRank();
					if (rankCounts.containsKey(rank)) {
						rankCounts.put(rank, rankCounts.get(rank) + 1);
					}
					else {
						rankCounts.put(rank, 1);
					}
				}
			}
		}

		List<Map.Entry<OfficerRank, Integer>> entries = new ArrayList<>(rankCounts.entrySet());
		Collections.sort(entries, new RankPopComparator());
		return entries;
	}

	
	private static class RankPopComparator implements Comparator<Map.Entry<OfficerRank, Integer>> {
		@Override
		public int compare(Map.Entry<OfficerRank, Integer> e1, Map.Entry<OfficerRank, Integer> e2) {
			int countCmp = Integer.compare(e1.getValue(), e2.getValue());
			if (countCmp != 0) {
				return countCmp;
			}
			return e1.getKey().compareTo(e2.getKey());
		}
	}


	private static class ShipComparator implements Comparator<Spaceship> {
		@Override
		public int compare(Spaceship s1, Spaceship s2) {
			int fireCmp = Integer.compare(s2.getFirePower(), s1.getFirePower());
			if (fireCmp != 0) {
				return fireCmp;
			}
			int yearCmp = Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
			if (yearCmp != 0) {
				return yearCmp;
			}
			return s1.getName().compareTo(s2.getName());
		}
	}

}
