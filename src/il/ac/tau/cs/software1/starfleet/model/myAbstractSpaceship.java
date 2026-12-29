package il.ac.tau.cs.software1.starfleet.model;

import java.util.HashSet;
import java.util.Set;


public abstract class myAbstractSpaceship implements Spaceship {
    private static final int BASE_FIRE_POWER = 10;
    private final String name;
    private final int commisionYear;
    private final float maximalSpeed;
    private  final Set<CrewMember> crewMembers;

    public myAbstractSpaceship(String name, int commisionYear, float maximalSpeed, Set <? extends CrewMember> crewMembers) {
        this.name = name;
        this.commisionYear = commisionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = new HashSet<>(crewMembers);
    }

    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public int getCommissionYear() {
        return commisionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }

    @Override
    public int getFirePower() {
        return BASE_FIRE_POWER;
    }
}
