package resumeonline;

import java.util.ArrayList;

import resumeonline.manager.ResumeManager;
import resumeonline.model.Education;
import resumeonline.model.Experience;
import resumeonline.model.Resume;
import resumeonline.model.Skill;
import resumeonline.util.InputHelper;

public class Main {

    public static void main(String[] args) {

        ResumeManager manager = new ResumeManager();

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("      RESUME MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Resume");
            System.out.println("2. Display All Resume");
            System.out.println("3. Search Resume By ID");
            System.out.println("4. Search Resume By Name");
            System.out.println("5. Delete Resume");
            System.out.println("6. Statistics");
            System.out.println("0. Exit");
            System.out.println("========================================");

            choice = InputHelper.inputChoice(0, 6);

            switch (choice) {

                case 1:
                    addResume(manager);
                    break;

                case 2:
                    manager.displayAll();
                    break;

                case 3:
                    searchById(manager);
                    break;

                case 4:
                    searchByName(manager);
                    break;

                case 5:
                    deleteResume(manager);
                    break;

                case 6:
                    manager.statistics();
                    break;

                case 0:
                    System.out.println("Thank you for using the program!");
                    break;
            }

        } while (choice != 0);

    }

    // ==========================
    // Thêm CV
    // ==========================

    public static void addResume(ResumeManager manager) {

        int id = InputHelper.inputInt("ID: ");
        String name = InputHelper.inputString("Full Name: ");
        String email = InputHelper.inputString("Email: ");
        String phone = InputHelper.inputString("Phone: ");
        String address = InputHelper.inputString("Address: ");
        String objective = InputHelper.inputString("Career Objective: ");

        System.out.println("\n===== EDUCATION =====");

        String school = InputHelper.inputString("School: ");
        String major = InputHelper.inputString("Major: ");
        int year = InputHelper.inputInt("Graduation Year: ");
        double gpa = InputHelper.inputDouble("GPA: ");

        Education education = new Education(
                school,
                major,
                year,
                gpa
        );

        System.out.println("\n===== EXPERIENCE =====");

        String company = InputHelper.inputString("Company: ");
        String position = InputHelper.inputString("Position: ");
        int years = InputHelper.inputInt("Years Experience: ");
        String description = InputHelper.inputString("Description: ");

        Experience experience = new Experience(
                company,
                position,
                years,
                description
        );

        ArrayList<Skill> skills = new ArrayList<>();

        int n = InputHelper.inputInt("Number of Skills: ");

        for (int i = 0; i < n; i++) {

            System.out.println("\nSkill " + (i + 1));

            String skillName = InputHelper.inputString("Skill Name: ");
            String level = InputHelper.inputString("Level: ");

            skills.add(new Skill(skillName, level));
        }

        Resume resume = new Resume(
                id,
                name,
                email,
                phone,
                address,
                objective,
                education,
                experience,
                skills
        );

        if (manager.addResume(resume)) {

            System.out.println("\n>>> Add Resume Successfully!");

        } else {

            System.out.println("\n>>> ID Already Exists!");
        }

    }

    // ==========================
    // Tìm theo ID
    // ==========================

    public static void searchById(ResumeManager manager) {

        int id = InputHelper.inputInt("Enter ID: ");

        Resume resume = manager.findById(id);

        if (resume == null) {

            System.out.println("Resume Not Found.");

        } else {

            System.out.println(resume);
        }

    }

    // ==========================
    // Tìm theo tên
    // ==========================

    public static void searchByName(ResumeManager manager) {

        String keyword = InputHelper.inputString("Enter Name: ");

        ArrayList<Resume> list = manager.findByName(keyword);

        if (list.isEmpty()) {

            System.out.println("Resume Not Found.");
            return;
        }

        for (Resume resume : list) {

            System.out.println(resume);
        }

    }

    // ==========================
    // Xóa
    // ==========================

    public static void deleteResume(ResumeManager manager) {

        int id = InputHelper.inputInt("Enter ID: ");

        if (manager.deleteResume(id)) {

            System.out.println("Delete Successfully.");

        } else {

            System.out.println("Resume Not Found.");
        }

    }

}