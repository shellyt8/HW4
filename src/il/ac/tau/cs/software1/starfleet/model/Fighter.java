package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Fighter extends myAbstractBattleship {
	private static final int BASE_MAINTENANCE_COST = 2500;
	private static final float ENGINE_COST_FACTOR = 1000f;

	// You may change the type of the parameter crewMembers to Set<? extends CrewMember>
	public Fighter(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
		// TODO (Question 2): implement
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	
	@Override
	public int getAnnualMaintenanceCost() {
		// TODO (Question 2): implement
		int engineCost = (int) (ENGINE_COST_FACTOR * getMaximalSpeed());
		return BASE_MAINTENANCE_COST + getWeaponsCost() + engineCost;
	}
}
