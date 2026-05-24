public class Grade {
    private Student student;
    private Course course;
    private double score;
    private String letterGrade;
    
    public Grade(Student student, Course course, double score) {
        this.student = student;
        this.course = course;
        this.score = score;
        this.letterGrade = calculateLetterGrade(score);
    }
    
    private String calculateLetterGrade(double score) {
        if (score >= 90) return "A (Professor is shocked!)";
        if (score >= 80) return "B (Acceptable, I suppose)";
        if (score >= 70) return "C (See me after class)";
        if (score >= 60) return "D (Disappointing)";
        return "F (Future fry cook)";
    }
    
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public double getScore() { return score; }
    public String getLetterGrade() { return letterGrade; }
}
