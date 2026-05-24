import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EnrollmentPanel extends JPanel {
    private ProfessorMcStrict parent;
    private JComboBox<Student> studentCombo;
    private JComboBox<Course> courseCombo;
    private DefaultComboBoxModel<Student> studentModel;
    private DefaultComboBoxModel<Course> courseModel;
    
    public EnrollmentPanel(ProfessorMcStrict parent) {
        this.parent = parent;
        setLayout(new GridBagLayout());
        setBackground(new Color(45, 45, 48));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Title
        JLabel title = new JLabel("Course Assignment Bureau");
        title.setForeground(new Color(0, 122, 204));
        title.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(title, gbc);
        
        // Student selection
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridx = 0; gbc.gridy = 1;
        add(createStyledLabel("Select Inmate:"), gbc);
        
        studentModel = new DefaultComboBoxModel<>();
        studentCombo = new JComboBox<>(studentModel);
        studentCombo.setPreferredSize(new Dimension(250, 25));
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(studentCombo, gbc);
        
        // Course selection
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(createStyledLabel("Assign to Course:"), gbc);
        
        courseModel = new DefaultComboBoxModel<>();
        courseCombo = new JComboBox<>(courseModel);
        courseCombo.setPreferredSize(new Dimension(250, 25));
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        add(courseCombo, gbc);
        
        // Enroll button
        JButton enrollButton = new JButton("Process Assignment");
        enrollButton.setBackground(new Color(0, 122, 204));
        enrollButton.setForeground(Color.WHITE);
        enrollButton.setFont(new Font("Arial", Font.BOLD, 14));
        enrollButton.setFocusPainted(false);
        enrollButton.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(enrollButton, gbc);
        
        // Status label
        JLabel statusLabel = new JLabel("");
        statusLabel.setForeground(Color.GREEN);
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        gbc.gridy = 4;
        add(statusLabel, gbc);
        
        // Refresh button
        JButton refreshButton = new JButton("Refresh Lists");
        refreshButton.setBackground(new Color(80, 80, 85));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        gbc.gridy = 5;
        add(refreshButton, gbc);
        
        // Event handling
        enrollButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Student selectedStudent = (Student) studentCombo.getSelectedItem();
                Course selectedCourse = (Course) courseCombo.getSelectedItem();
                
                if (selectedStudent == null) {
                    JOptionPane.showMessageDialog(EnrollmentPanel.this,
                        "No inmate selected. Did they escape?",
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (selectedCourse == null) {
                    JOptionPane.showMessageDialog(EnrollmentPanel.this,
                        "No course selected. What are they supposed to learn?",
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Check if already enrolled
                if (selectedStudent.getEnrolledCourses().contains(selectedCourse)) {
                    JOptionPane.showMessageDialog(EnrollmentPanel.this,
                        selectedStudent.getName() + " is already suffering through " + selectedCourse.getName(),
                        "Duplicate", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                selectedStudent.enrollInCourse(selectedCourse);
                selectedCourse.addStudent(selectedStudent);
                
                statusLabel.setText(selectedStudent.getName() + " has been assigned to " + selectedCourse.getName());
                
                // Clear after 3 seconds
                Timer timer = new Timer(3000, evt -> statusLabel.setText(""));
                timer.setRepeats(false);
                timer.start();
            }
        });
        
        refreshButton.addActionListener(e -> refreshLists());
        
        // Initial population
        refreshLists();
    }
    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        return label;
    }
    
    public void refreshLists() {
        studentModel.removeAllElements();
        for (Student s : parent.getStudents()) {
            studentModel.addElement(s);
        }
        
        courseModel.removeAllElements();
        for (Course c : parent.getCourses()) {
            courseModel.addElement(c);
        }
    }
}