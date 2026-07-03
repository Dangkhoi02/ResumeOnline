package resumeonline.model;

public class Experience {

    private String company;
    private String position;
    private int yearsExperience;
    private String description;

    public Experience() {
    }

    public Experience(String company, String position,
                      int yearsExperience, String description) {

        this.company = company;
        this.position = position;
        this.yearsExperience = yearsExperience;
        this.description = description;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getYearsExperience() {
        return yearsExperience;
    }

    public void setYearsExperience(int yearsExperience) {
        this.yearsExperience = yearsExperience;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {

        return "Company : " + company +
               "\nPosition : " + position +
               "\nYears : " + yearsExperience +
               "\nDescription : " + description;
    }
}