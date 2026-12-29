package il.ac.tau.cs.software1.starfleet.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    private final List<Weapon> weapons;

    public myAbstractBattleship(String name, int commisionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commisionYear, maximalSpeed, crewMembers);
        this.weapons = new ArrayList<>(weapons);
    }

    public List<Weapon> getWeapon() {
        return weapons;
    }

    @Override
    public int getFirePower() {
        int totalFirePower = super.getFirePower();
        for (Weapon weapon : weapons) {
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }

    protected int getWeaponsCost() {
        int totalCost = 0;
        for (Weapon weapon : weapons) {
            totalCost += weapon.getAnnualMaintenanceCost();
        }
        return totalCost;
    }

    @Override
    public String toString() {
        return super.toString()
        + "\n\tWeaponArray=" + getWeapon();
    }
}
