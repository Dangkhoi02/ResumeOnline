package resumeonline.manager;

import java.util.ArrayList;
import resumeonline.model.Resume;

public class ResumeManager {

    private ArrayList<Resume> resumeList;

    // Constructor
    public ResumeManager() {
        resumeList = new ArrayList<>();
    }

    // Thêm CV
    public boolean addResume(Resume resume) {

        if (findById(resume.getId()) != null) {
            return false;
        }

        resumeList.add(resume);
        return true;
    }

    // Hiển thị tất cả CV
    public void displayAll() {

        if (resumeList.isEmpty()) {

            System.out.println("\nDanh sách CV rỗng.");
            return;
        }

        for (Resume resume : resumeList) {

            System.out.println(resume);
        }
    }

    // Tìm theo ID
    public Resume findById(int id) {

        for (Resume resume : resumeList) {

            if (resume.getId() == id) {

                return resume;
            }
        }

        return null;
    }

    // Tìm theo tên
    public ArrayList<Resume> findByName(String keyword) {

        ArrayList<Resume> result = new ArrayList<>();

        keyword = keyword.toLowerCase();

        for (Resume resume : resumeList) {

            if (resume.getFullName().toLowerCase().contains(keyword)) {

                result.add(resume);
            }
        }

        return result;
    }

    // Xóa CV
    public boolean deleteResume(int id) {

        Resume resume = findById(id);

        if (resume == null) {

            return false;
        }

        resumeList.remove(resume);

        return true;
    }

    // Tổng số CV
    public int getTotalResume() {

        return resumeList.size();
    }

    // Tổng số kỹ năng
    public int getTotalSkill() {

        int total = 0;

        for (Resume resume : resumeList) {

            total += resume.getSkills().size();
        }

        return total;
    }

    // Thống kê
    public void statistics() {

        System.out.println("\n========== STATISTICS ==========");

        System.out.println("Total Resume : " + getTotalResume());

        System.out.println("Total Skill : " + getTotalSkill());

        System.out.println("===============================");
    }

}
