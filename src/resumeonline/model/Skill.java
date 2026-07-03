package resumeonline.model;

public class Skill {

    private String skillName;
    private String level;

    public Skill() {
    }

    public Skill(String skillName, String level) {

        this.skillName = skillName;
        this.level = level;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    @Override
    public String toString() {

        return skillName + " (" + level + ")";
    }
}