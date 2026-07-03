package resumeonline.model;

public class Education {

    private String schoolName;
    private String major;
    private int graduationYear;
    private double gpa;

    // Constructor không tham số
    public Education() {
    }

    // Constructor có tham số
    public Education(String schoolName, String major, int graduationYear, double gpa) {
        this.schoolName = schoolName;
        this.major = major;
        this.graduationYear = graduationYear;
        this.gpa = gpa;
    }

    // Getter & Setter
    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "School : " + schoolName +
               "\nMajor : " + major +
               "\nGraduation Year : " + graduationYear +
               "\nGPA : " + gpa;
    }
}