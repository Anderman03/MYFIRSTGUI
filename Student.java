import java.util.ArrayList;
import java.util.List;

public class Student {
    private int id;
    private String name;
    private String major;
    private String email;
    private List<Course> enrolledCourses;
    
    public Student(int id, String name, String major, String email) {
        this.id = id;
        this.name = name;
        this.major = major;
        this.email = email;
        this.enrolledCourses = new ArrayList<>();
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    
    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }
    
    @Override
    public String toString() {
        return name + " (ID: " + id + ")";
    }
}
