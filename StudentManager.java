import java.io.*;
import java.util.*;

public class StudentManager {
    private List<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.dat";

    public StudentManager() {
        loadFromFile();
    }

    public void addStudent(Student student) {
        students.add(student);
        saveToFile();
    }

    public void updateStudent(int roll, Student updated) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRollNumber() == roll) {
                students.set(i, updated);
                break;
            }
        }
        saveToFile();
    }

    public void deleteStudent(int roll) {
        students.removeIf(s -> s.getRollNumber() == roll);
        saveToFile();
    }

    public Student searchStudent(int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll)
                return s;
        }
        return null;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (List<Student>) ois.readObject();
        } catch (Exception e) {
            students = new ArrayList<>(); // First time run or file error
        }
    }
}
