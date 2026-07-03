package resumeonline.model;

import java.util.ArrayList;

public class Resume {

    private int id;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String careerObjective;

    private Education education;
    private Experience experience;
    private ArrayList<Skill> skills;

    public Resume() {

        skills = new ArrayList<>();
    }

    public Resume(int id,
                  String fullName,
                  String email,
                  String phone,
                  String address,
                  String careerObjective,
                  Education education,
                  Experience experience,
                  ArrayList<Skill> skills) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.careerObjective = careerObjective;
        this.education = education;
        this.experience = experience;
        this.skills = skills;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCareerObjective() {
        return careerObjective;
    }

    public void setCareerObjective(String careerObjective) {
        this.careerObjective = careerObjective;
    }

    public Education getEducation() {
        return education;
    }

    public void setEducation(Education education) {
        this.education = education;
    }

    public Experience getExperience() {
        return experience;
    }

    public void setExperience(Experience experience) {
        this.experience = experience;
    }

    public ArrayList<Skill> getSkills() {
        return skills;
    }

    public void setSkills(ArrayList<Skill> skills) {
        this.skills = skills;
    }

    @Override
    public String toString() {

        StringBuilder result = new StringBuilder();

        result.append("\n==============================");
        result.append("\nID : ").append(id);
        result.append("\nName : ").append(fullName);
        result.append("\nEmail : ").append(email);
        result.append("\nPhone : ").append(phone);
        result.append("\nAddress : ").append(address);
        result.append("\nObjective : ").append(careerObjective);

        result.append("\n\n----- Education -----\n");
        result.append(education);

        result.append("\n\n----- Experience -----\n");
        result.append(experience);

        result.append("\n\n----- Skills -----\n");

        for (Skill skill : skills) {
            result.append(skill).append("\n");
        }

        result.append("==============================");

        return result.toString();
    }
}