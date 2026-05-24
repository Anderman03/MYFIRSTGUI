import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentPanel extends JPanel {
    private ProfessorMcStrict parent;
    private CardLayout cards;
    private JPanel contentPanel;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    
    public StudentPanel(ProfessorMcStrict parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setBackground(new Color(45, 45, 48));
        
        // Top button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(60, 60, 65));
        
        JButton addButton = createStyledButton("Register New Inmate");
        JButton viewButton = createStyledButton("View The Roster");
        JButton updateButton = createStyledButton("Correct a Record");
        
        addButton.addActionListener(e -> showAddStudent());
        viewButton.addActionListener(e -> showViewStudents());
        updateButton.addActionListener(e -> showUpdateStudent());
        
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(updateButton);
        
        add(buttonPanel, BorderLayout.NORTH);
        
        // Content area with CardLayout
        cards = new CardLayout();
        contentPanel = new JPanel(cards);
        contentPanel.setBackground(new Color(45, 45, 48));
        
        contentPanel.add(createAddPanel(), "ADD");
        contentPanel.add(createViewPanel(), "VIEW");
        contentPanel.add(createUpdatePanel(), "UPDATE");
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(0, 122, 204));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }
    
    private JPanel createAddPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(45, 45, 48));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Form fields
        JLabel idLabel = createStyledLabel("Inmate ID Number:");
        JTextField idField = new JTextField(15);
        
        JLabel nameLabel = createStyledLabel("Full Name:");
        JTextField nameField = new JTextField(15);
        
        JLabel majorLabel = createStyledLabel("Alleged Major:");
        JTextField majorField = new JTextField(15);
        
        JLabel emailLabel = createStyledLabel("Electronic Mail:");
        JTextField emailField = new JTextField(15);
        
        JButton submitButton = createStyledButton("Process Into System");
        
        // Layout
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(idLabel, gbc);
        gbc.gridx = 1;
        panel.add(idField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(majorLabel, gbc);
        gbc.gridx = 1;
        panel.add(majorField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(emailLabel, gbc);
        gbc.gridx = 1;
        panel.add(emailField, gbc);
        
        gbc.gridx = 1; gbc.gridy = 4;
        panel.add(submitButton, gbc);
        
        // Event handling with anonymous inner class
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText().trim());
                    String name = nameField.getText().trim();
                    String major = majorField.getText().trim();
                    String email = emailField.getText().trim();
                    
                    if (name.isEmpty() || major.isEmpty() || email.isEmpty()) {
                        throw new IllegalArgumentException("Empty fields detected!");
                    }
                    
                    Student student = new Student(id, name, major, email);
                    parent.addStudent(student);
                    
                    // Clear fields
                    idField.setText("");
                    nameField.setText("");
                    majorField.setText("");
                    emailField.setText("");
                    
                    JOptionPane.showMessageDialog(panel, 
                        name + " has been successfully registered as inmate #" + id,
                        "Welcome to the System", JOptionPane.INFORMATION_MESSAGE);
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel,
                        "ID must be a number, not ancient runes!",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(panel,
                        ex.getMessage(),
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        return panel;
    }
    
    private JPanel createViewPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(45, 45, 48));
        
        // Create table
        String[] columns = {"ID", "Name", "Major", "Email", "Courses"};
        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);
        studentTable.setBackground(new Color(60, 60, 65));
        studentTable.setForeground(Color.WHITE);
        studentTable.setGridColor(new Color(100, 100, 105));
        
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.getViewport().setBackground(new Color(45, 45, 48));
        
        JButton refreshButton = createStyledButton("Refresh Roster");
        refreshButton.addActionListener(e -> refreshTable());
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(refreshButton, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createUpdatePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(45, 45, 48));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JLabel idLabel = createStyledLabel("Inmate ID to Update:");
        JTextField idField = new JTextField(15);
        JButton findButton = createStyledButton("Locate Inmate");
        
        JLabel nameLabel = createStyledLabel("New Name:");
        JTextField nameField = new JTextField(15);
        nameField.setEnabled(false);
        
        JLabel majorLabel = createStyledLabel("New Major:");
        JTextField majorField = new JTextField(15);
        majorField.setEnabled(false);
        
        JLabel emailLabel = createStyledLabel("New Email:");
        JTextField emailField = new JTextField(15);
        emailField.setEnabled(false);
        
        JButton updateButton = createStyledButton("Apply Corrections");
        updateButton.setEnabled(false);
        
        // Layout
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(idLabel, gbc);
        gbc.gridx = 1;
        panel.add(idField, gbc);
        gbc.gridx = 2;
        panel.add(findButton, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(majorLabel, gbc);
        gbc.gridx = 1;
        panel.add(majorField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(emailLabel, gbc);
        gbc.gridx = 1;
        panel.add(emailField, gbc);
        
        gbc.gridx = 1; gbc.gridy = 4;
        panel.add(updateButton, gbc);
        
        // Find button action
        findButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                Student found = null;
                for (Student s : parent.getStudents()) {
                    if (s.getId() == id) {
                        found = s;
                        break;
                    }
                }
                
                if (found != null) {
                    nameField.setText(found.getName());
                    majorField.setText(found.getMajor());
                    emailField.setText(found.getEmail());
                    nameField.setEnabled(true);
                    majorField.setEnabled(true);
                    emailField.setEnabled(true);
                    updateButton.setEnabled(true);
                    
                    JOptionPane.showMessageDialog(panel,
                        "Inmate located. You may now apply corrections.",
                        "Found", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(panel,
                        "No inmate found with that ID. Perhaps they escaped?",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel,
                    "ID must be numeric. Try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Update button action
        updateButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                for (Student s : parent.getStudents()) {
                    if (s.getId() == id) {
                        s.setName(nameField.getText().trim());
                        s.setMajor(majorField.getText().trim());
                        s.setEmail(emailField.getText().trim());
                        
                        JOptionPane.showMessageDialog(panel,
                            "Record updated successfully.",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                        
                        // Reset
                        idField.setText("");
                        nameField.setText("");
                        majorField.setText("");
                        emailField.setText("");
                        nameField.setEnabled(false);
                        majorField.setEnabled(false);
                        emailField.setEnabled(false);
                        updateButton.setEnabled(false);
                        return;
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel,
                    "Something went wrong: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        return panel;
    }
    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        return label;
    }
    
    private void showAddStudent() {
        cards.show(contentPanel, "ADD");
    }
    
    private void showViewStudents() {
        cards.show(contentPanel, "VIEW");
        refreshTable();
    }
    
    private void showUpdateStudent() {
        cards.show(contentPanel, "UPDATE");
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : parent.getStudents()) {
            String courses = s.getEnrolledCourses().isEmpty() ? 
                "None (Slacker!)" : String.valueOf(s.getEnrolledCourses().size());
            tableModel.addRow(new Object[]{
                s.getId(), s.getName(), s.getMajor(), s.getEmail(), courses
            });
        }
    }
}