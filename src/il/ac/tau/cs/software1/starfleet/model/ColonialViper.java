package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew is human.
 */
public class ColonialViper extends myAbstractBattleship {
	private static final int BASE_COST = 4000;
	private static final int COST_PER_CREW_MEMBER = 500;
	private static final int ENGINE_COST = 500;

	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_COST
				+ getWeaponsCost()
				+ COST_PER_CREW_MEMBER * getCrewMembers().size()
				+ (int) (ENGINE_COST * getMaximalSpeed());
	}
}