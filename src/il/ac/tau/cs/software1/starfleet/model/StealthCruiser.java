package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter with a cloaking device.
 */
public class StealthCruiser extends Fighter {
	private static final int CLOAKING_DEVICE_COST = 50;
	private static final Weapon STANDARD_WEAPON = new Weapon("Laser Cannons", 10, 100);

	// The number of StealthCruiser objects that were created so far, in the whole program
	private static int numberOfCruisers = 0;

	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		numberOfCruisers++;
	}

	// A ship with the standard weapons
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
		this(name, commissionYear, maximalSpeed, crewMembers, List.of(STANDARD_WEAPON));
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return super.getAnnualMaintenanceCost() + CLOAKING_DEVICE_COST * numberOfCruisers;
	}
}