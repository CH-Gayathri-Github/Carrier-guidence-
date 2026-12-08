/**
 * Career.java
 * Model class representing a Career entity.
 */
public class Career {
    private int careerId;
    private String title;
    private String field;
    private String requiredSkills; // comma separated keywords
    private String educationRequired;
    private double avgSalary;
    private String growthProspect;

    public Career() {
    }

    public Career(String title, String field, String requiredSkills,
                   String educationRequired, double avgSalary, String growthProspect) {
        this.title = title;
        this.field = field;
        this.requiredSkills = requiredSkills;
        this.educationRequired = educationRequired;
        this.avgSalary = avgSalary;
        this.growthProspect = growthProspect;
    }

    public int getCareerId() {
        return careerId;
    }

    public void setCareerId(int careerId) {
        this.careerId = careerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(String requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public String getEducationRequired() {
        return educationRequired;
    }

    public void setEducationRequired(String educationRequired) {
        this.educationRequired = educationRequired;
    }

    public double getAvgSalary() {
        return avgSalary;
    }

    public void setAvgSalary(double avgSalary) {
        this.avgSalary = avgSalary;
    }

    public String getGrowthProspect() {
        return growthProspect;
    }

    public void setGrowthProspect(String growthProspect) {
        this.growthProspect = growthProspect;
    }

    @Override
    public String toString() {
        return String.format(
                "[ID:%d] %s (%s)%n    Skills Needed : %s%n    Education    : %s%n    Avg Salary    : Rs.%.2f | Growth: %s",
                careerId, title, field, requiredSkills, educationRequired, avgSalary, growthProspect);
    }
}
