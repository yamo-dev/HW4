package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember {
    private String name;
    private int age;
    private int yearsInService;

    protected myAbstractCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }
    @Override
    public String getName() {
        return name;
    }
    @Override
    public int getAge() {
        return age;
    }
    @Override
    public int getYearsInService() {
        return yearsInService;  
    }
    @Override
    public int hashCode() {
        return name.hashCode();
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof myAbstractCrewMember)) return false;
        myAbstractCrewMember other = (myAbstractCrewMember) obj;
        return name.equals(other.name);
    }
}
