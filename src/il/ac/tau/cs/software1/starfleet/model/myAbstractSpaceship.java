package il.ac.tau.cs.software1.starfleet.model;

import java.util.HashSet;
import java.util.Objects;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Spaceship)) {
            return false;
        }
        Spaceship other = (Spaceship) o;
        return Objects.equals(getName(), other.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
         + "\n\tName=" + getName()
          + "\n\tCommissionYear=" + getCommissionYear()
          + "\n\tMaximalSpeed=" + getMaximalSpeed()
          + "\n\tFirePower=" + getFirePower()
          + "\n\tCrewMembers=" + getCrewMembers().size()
          + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
