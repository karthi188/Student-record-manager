import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private static final String FILE_NAME = "students.csv";
    private List<Student> students = new ArrayList<>();

    public StudentManager() {
        loadFromFile();
    }

    public boolean addStudent(Student s) {
        if (findById(s.getId()) != null) {
            return false; // ID already exists
        }
        students.add(s);
        saveToFile();
        return true;
    }

    public void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean updateStudent(int id, String name, String dept, double cgpa) {
        Student s = findById(id);
        if (s == null) {
            return false;
        }
        s.setName(name);
        s.setDepartment(dept);
        s.setCgpa(cgpa);
        saveToFile();
        return true;
    }

    public boolean deleteStudent(int id) {
        Student s = findById(id);
        if (s == null) {
            return false;
        }
        students.remove(s);
        saveToFile();
        return true;
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(s.toCsv());
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(Student.fromCsv(line));
                }
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
