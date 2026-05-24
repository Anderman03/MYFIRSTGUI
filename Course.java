import java.util.ArrayList;
import java.util.List;

public class Course {
    private String code;
    private String name;
    private int credits;
    private List<Student> enrolledStudents;
    
    public Course(String code, String name, int credits) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.enrolledStudents = new ArrayList<>();
    }
    
    public String getCode() { return code; }
    public String getName() { return name; }
    public int getCredits() { return credits; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    
    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }
    
    @Override
    public String toString() {
        return code + " - " + name;
    }
}