import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorMcStrict extends JFrame {
    private List<Student> students;
    private List<Course> courses;
    private List<Grade> grades;
    
    public ProfessorMcStrict() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
        grades = new ArrayList<>();
        
        // Add some default courses so there is something to enroll in
        courses.add(new Course("CS101", "Intro to Napping", 3));
        courses.add(new Course("CS202", "Advanced Procrastination", 4));
        courses.add(new Course("CS303", "Quantum Meme Theory", 3));
        courses.add(new Course("ART101", "Interpretive Dance for Coders", 2));
        
        setTitle("Professor McStrict's Detention Center");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); // Center on screen
        
        // Set a nice color scheme
        getContentPane().setBackground(new Color(45, 45, 48));
        
        // Create tabbed pane
        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(new Color(60, 60, 65));
        tabs.setForeground(Color.WHITE);
        tabs.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Add tabs with creative names
        tabs.addTab("Student Inmate Registry", new StudentPanel(this));
        tabs.addTab("Course Assignment (Not the fun kind)", new EnrollmentPanel(this));
        tabs.addTab("Judgment Day (Grades)", new GradePanel(this));
        
        add(tabs);
    }
    
    // Getters for data access
    public List<Student> getStudents() { return students; }
    public List<Course> getCourses() { return courses; }
    public List<Grade> getGrades() { return grades; }
    
    public void addStudent(Student student) {
        students.add(student);
    }
    
    public void addGrade(Grade grade) {
        grades.add(grade);
    }
    
    public static void main(String[] args) {
        // Best practice: start GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            ProfessorMcStrict app = new ProfessorMcStrict();
            app.setVisible(true);
        });
    }
}