import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GradePanel extends JPanel {
    private ProfessorMcStrict parent;
    private JComboBox<Student> studentCombo;
    private JComboBox<Course> courseCombo;
    private JTextField scoreField;
    private DefaultComboBoxModel<Student> studentModel;
    private DefaultComboBoxModel<Course> courseModel;
    private JTable gradeTable;
    private DefaultTableModel gradeTableModel;
    
    public GradePanel(ProfessorMcStrict parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setBackground(new Color(45, 45, 48));
        
        // Top form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(45, 45, 48));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Student dropdown
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(createStyledLabel("Judge This Inmate:"), gbc);
        
        studentModel = new DefaultComboBoxModel<>();
        studentCombo = new JComboBox<>(studentModel);
        studentCombo.setPreferredSize(new Dimension(200, 25));
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(studentCombo, gbc);
        
        // Course dropdown (only shows enrolled courses)
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(createStyledLabel("Select Their Torture:"), gbc);
        
        courseModel = new DefaultComboBoxModel<>();
        courseCombo = new JComboBox<>(courseModel);
        courseCombo.setPreferredSize(new Dimension(200, 25));
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(courseCombo, gbc);
        
        // Score field
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(createStyledLabel("Numerical Verdict (0-100):"), gbc);
        
        scoreField = new JTextField(10);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(scoreField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(45, 45, 48));
        
        JButton assignButton = new JButton("Pass Judgment");
        assignButton.setBackground(new Color(0, 122, 204));
        assignButton.setForeground(Color.WHITE);
        assignButton.setFont(new Font("Arial", Font.BOLD, 12));
        assignButton.setFocusPainted(false);
        
        JButton refreshButton = new JButton("Refresh Lists");
        refreshButton.setBackground(new Color(80, 80, 85));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        
        JButton viewGradesButton = new JButton("View All Verdicts");
        viewGradesButton.setBackground(new Color(80, 80, 85));
        viewGradesButton.setForeground(Color.WHITE);
        viewGradesButton.setFocusPainted(false);
        
        buttonPanel.add(assignButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(viewGradesButton);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);
        
        add(formPanel, BorderLayout.NORTH);
        
        // Grade table
        String[] columns = {"Student", "Course", "Score", "Verdict"};
        gradeTableModel = new DefaultTableModel(columns, 0);
        gradeTable = new JTable(gradeTableModel);
        gradeTable.setBackground(new Color(60, 60, 65));
        gradeTable.setForeground(Color.WHITE);
        gradeTable.setGridColor(new Color(100, 100, 105));
        
        JScrollPane scrollPane = new JScrollPane(gradeTable);
        scrollPane.getViewport().setBackground(new Color(45, 45, 48));
        add(scrollPane, BorderLayout.CENTER);
        
        // Event handling
        studentCombo.addActionListener(e -> updateCourseList());
        
        assignButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Student student = (Student) studentCombo.getSelectedItem();
                    Course course = (Course) courseCombo.getSelectedItem();
                    double score = Double.parseDouble(scoreField.getText().trim());
                    
                    if (student == null || course == null) {
                        JOptionPane.showMessageDialog(GradePanel.this,
                            "Select both an inmate and a course!",
                            "Incomplete", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    
                    if (score < 0 || score > 100) {
                        throw new IllegalArgumentException("Score must be between 0 and 100!");
                    }
                    
                    Grade grade = new Grade(student, course, score);
                    parent.addGrade(grade);
                    
                    scoreField.setText("");
                    refreshGradeTable();
                    
                    JOptionPane.showMessageDialog(GradePanel.this,
                        "Judgment recorded: " + grade.getLetterGrade(),
                        "Verdict Delivered", JOptionPane.INFORMATION_MESSAGE);
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(GradePanel.this,
                        "Score must be a number, not a letter grade!",
                        "Error", JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(GradePanel.this,
                        ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        refreshButton.addActionListener(e -> refreshLists());
        viewGradesButton.addActionListener(e -> refreshGradeTable());
        
        refreshLists();
    }
    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        return label;
    }
    
    private void updateCourseList() {
        courseModel.removeAllElements();
        Student selected = (Student) studentCombo.getSelectedItem();
        if (selected != null) {
            for (Course c : selected.getEnrolledCourses()) {
                courseModel.addElement(c);
            }
        }
    }
    
    private void refreshLists() {
        studentModel.removeAllElements();
        for (Student s : parent.getStudents()) {
            studentModel.addElement(s);
        }
        updateCourseList();
    }
    
    private void refreshGradeTable() {
        gradeTableModel.setRowCount(0);
        for (Grade g : parent.getGrades()) {
            gradeTableModel.addRow(new Object[]{
                g.getStudent().getName(),
                g.getCourse().getName(),
                g.getScore(),
                g.getLetterGrade()
            });
        }
    }
}
