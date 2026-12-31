package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class myAbstractSpaceship implements  Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    private static final int BASIC_FIRE_POWER = 10;

    protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }
    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCommissionYear() {
        return commissionYear;  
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
        return BASIC_FIRE_POWER;
    }
     @Override
    public int hashCode() {
        return name.hashCode();
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof myAbstractSpaceship)) return false;
        myAbstractSpaceship other = (myAbstractSpaceship) obj;
        return name.equals(other.name);
    }
    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "\n\tName=" + name
                + "\n\tCommissionYear=" + commissionYear
                + "\n\tMaximalSpeed=" + maximalSpeed
                + "\n\tFirePower=" + getFirePower()
                + "\n\tCrewMembers=" + crewMembers.size()
                + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost()
                ;
}

}
