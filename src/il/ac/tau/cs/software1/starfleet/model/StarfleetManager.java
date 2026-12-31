package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in
	 * descending order by
	 * fire power, and then in descending order by commission year, and finally in
	 * ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear(Collection<Spaceship> fleet) {
		List<Spaceship> sorted = new ArrayList<>(fleet);
		Collections.sort(sorted, (s1, s2) -> {
			int firePowerComparison = Integer.compare(s2.getFirePower(), s1.getFirePower());
			if (firePowerComparison != 0) {
				return firePowerComparison;
			}
			int commissionYearComparison = Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
			if (commissionYearComparison != 0) {
				return commissionYearComparison;
			}
			return s1.getName().compareTo(s2.getName());
		});
		List<String> descriptions = new ArrayList<>();
		for (Spaceship ship : sorted) {
			descriptions.add(ship.toString());
		}
		return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the
	 * number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> counts = new TreeMap<>();
		for (Spaceship ship : fleet) {
			String className = ship.getClass().getSimpleName();
			counts.put(className, counts.getOrDefault(className, 0) + 1);
		}
		return counts;
	}

	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of
	 * maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost(Collection<Spaceship> fleet) {
		int totalCost = 0;
		for (Spaceship ship : fleet) {
			totalCost += ship.getAnnualMaintenanceCost();
		}
		return totalCost;

	}

	/**
	 * Returns a set containing the names of all the fleet's weapons installed on
	 * any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> names = new TreeSet<>();
		for (Spaceship ship : fleet) {
			if (ship instanceof myAbstractBattleship) {
				myAbstractBattleship battleship = (myAbstractBattleship) ship;
				for (Weapon weapon : battleship.getWeapon()) {
					names.add(weapon.getName());
				}
			}
		}
		return names;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given
	 * fleet's ships.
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
	 * Returns the average age of all officers serving on board of the given fleet's
	 * ships.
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
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to
	 * his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> result = new HashMap<>();
		for (Spaceship ship : fleet) {
			Officer highest = null;
			for (CrewMember member : ship.getCrewMembers()) {
				if (member instanceof Officer) {
					Officer officer = (Officer) member;
					if (highest == null || officer.getRank().compareTo(highest.getRank()) > 0) {
						highest = officer;
					}
				}
			}

			if (highest != null) {
				result.put(highest, ship);
			}
		}

		return result;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of
	 * its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences,
	 * and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer
	 * has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> counts = new HashMap<>();
		for (Spaceship ship : fleet) {
			for (CrewMember member : ship.getCrewMembers()) {
				if (member instanceof Officer) {
					OfficerRank rank = ((Officer) member).getRank();
					counts.put(rank, counts.getOrDefault(rank, 0) + 1);
				}
			}
		}

		List<Map.Entry<OfficerRank, Integer>> sorted = new ArrayList<>(counts.entrySet());
		Collections.sort(sorted, (e1, e2) -> {
			int countComparison = Integer.compare(e1.getValue(), e2.getValue());
			if (countComparison != 0) {
				return countComparison;
			}
			return e1.getKey().compareTo(e2.getKey());
		});
		return sorted;
	}

}
