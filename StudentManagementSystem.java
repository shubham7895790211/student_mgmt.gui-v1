import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem extends JFrame {
    private JTextField nameField, rollField, gradeField, deptField;
    private JTextArea displayArea;
    private StudentManager manager;

    public StudentManagementSystem() {
        manager = new StudentManager();
        setTitle("Student Management System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        Font font = new Font("Segoe UI", Font.PLAIN, 15);

        // 🔷 Form Panel
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        JLabel nameLabel = new JLabel("Name:");
        JLabel rollLabel = new JLabel("Roll Number:");
        JLabel gradeLabel = new JLabel("Grade:");
        JLabel deptLabel = new JLabel("Department:");

        nameField = new JTextField();
        rollField = new JTextField();
        gradeField = new JTextField();
        deptField = new JTextField();

        JComponent[] inputs = {nameLabel, nameField, rollLabel, rollField, gradeLabel, gradeField, deptLabel, deptField};
        for (JComponent comp : inputs) comp.setFont(font);

        formPanel.add(nameLabel); formPanel.add(nameField);
        formPanel.add(rollLabel); formPanel.add(rollField);
        formPanel.add(gradeLabel); formPanel.add(gradeField);
        formPanel.add(deptLabel); formPanel.add(deptField);

        add(formPanel, BorderLayout.NORTH);

        // 🔸 Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        String[] btnNames = {"Add", "Update", "Delete", "Search", "Show All", "Exit"};
        JButton[] buttons = new JButton[btnNames.length];

        for (int i = 0; i < btnNames.length; i++) {
            buttons[i] = new JButton(btnNames[i]);
            buttons[i].setFont(new Font("Segoe UI", Font.PLAIN, 13));
            buttons[i].setPreferredSize(new Dimension(90, 30));
            buttonPanel.add(buttons[i]);
        }

        add(buttonPanel, BorderLayout.CENTER);

        // 🟨 Display Area
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        displayArea.setEditable(false);
        displayArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student Records"));

        add(scrollPane, BorderLayout.SOUTH);

        // ✅ Button Actions
        buttons[0].addActionListener(e -> addStudent());
        buttons[1].addActionListener(e -> updateStudent());
        buttons[2].addActionListener(e -> deleteStudent());
        buttons[3].addActionListener(e -> searchStudent());
        buttons[4].addActionListener(e -> showAllStudents());
        buttons[5].addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private Student getStudentFromFields() {
        try {
            String name = nameField.getText().trim();
            int roll = Integer.parseInt(rollField.getText().trim());
            String grade = gradeField.getText().trim();
            String dept = deptField.getText().trim();

            if (name.isEmpty() || grade.isEmpty() || dept.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.");
                return null;
            }
            return new Student(name, roll, grade, dept);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Roll Number must be numeric.");
            return null;
        }
    }

    private void addStudent() {
        Student s = getStudentFromFields();
        if (s != null) {
            manager.addStudent(s);
            JOptionPane.showMessageDialog(this, "Student added successfully.");
            clearFields();
        }
    }

    private void updateStudent() {
        Student s = getStudentFromFields();
        if (s != null) {
            manager.updateStudent(s.getRollNumber(), s);
            JOptionPane.showMessageDialog(this, "Student updated.");
            clearFields();
        }
    }

    private void deleteStudent() {
        try {
            int roll = Integer.parseInt(rollField.getText().trim());
            manager.deleteStudent(roll);
            JOptionPane.showMessageDialog(this, "Student deleted.");
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid roll number.");
        }
    }

    private void searchStudent() {
        try {
            int roll = Integer.parseInt(rollField.getText().trim());
            Student s = manager.searchStudent(roll);
            displayArea.setText((s != null) ? "FOUND:\n" + s.toString() : "Student not found.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid roll number.");
        }
    }

    private void showAllStudents() {
        StringBuilder sb = new StringBuilder("All Students:\n\n");
        for (Student s : manager.getAllStudents()) {
            sb.append(s.toString()).append("\n");
        }
        displayArea.setText(sb.toString());
    }

    private void clearFields() {
        nameField.setText("");
        rollField.setText("");
        gradeField.setText("");
        deptField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentManagementSystem::new);
    }
}
