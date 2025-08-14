import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Comparator;

class Student {
    private int rollNo;
    private String name;
    private int year;
    private String branch;
    private String phoneNo;
    private ArrayList<String> documents = new ArrayList<>();

    public Student(int rollNo, String name, int year, String branch, String phoneNo) {
        this.rollNo = rollNo;
        this.name = name;
        this.year = year;
        this.branch = branch;
        this.phoneNo = phoneNo;
    }

    public int getRollNo() { return rollNo; }
    public void setRollNo(int rollNo) { this.rollNo = rollNo; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }
    public ArrayList<String> getDocuments() { return documents; }
}

public class StudentGUI extends JFrame {

    private static ArrayList<Student> students = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;

    public StudentGUI() {
        setTitle("Student Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Navbar with exit button and logo
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(new Color(30, 144, 255));

        JLabel title = new JLabel("Student Management System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setBackground(new Color(220, 20, 60));
        exitBtn.setFocusPainted(false);
        exitBtn.addActionListener(e -> System.exit(0));

        // Logo
        ImageIcon logo = new ImageIcon(new ImageIcon("logo.png").getImage().getScaledInstance(50,50,Image.SCALE_SMOOTH));
        JLabel logoLabel = new JLabel(logo);

        navbar.add(logoLabel, BorderLayout.WEST);
        navbar.add(title, BorderLayout.CENTER);
        navbar.add(exitBtn, BorderLayout.EAST);

        add(navbar, BorderLayout.NORTH);

        // Table
        String[] columns = {"Roll No", "Name", "Year", "Branch", "Phone"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(new Color(245,245,245));

        JButton showBtn = new JButton("Show All");
        JButton searchBtn = new JButton("Search");
        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");

        buttonPanel.add(showBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Default students
        addDefaultStudents();

        // Button actions
        showBtn.addActionListener(e -> showAllStudents());
        searchBtn.addActionListener(e -> searchStudent());
        addBtn.addActionListener(e -> addStudent());
        editBtn.addActionListener(e -> openStudentWindow(true));
        deleteBtn.addActionListener(e -> deleteStudent());

        // Double click to open student window
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openStudentWindow(false);
                }
            }
        });

        showAllStudents();
    }

    private void addDefaultStudents() {
        students.add(new Student(1, "Alice", 1, "CSE", "9876543210"));
        students.add(new Student(2, "Bob", 2, "ECE", "8765432109"));
        students.add(new Student(3, "Charlie", 3, "ME", "7654321098"));
        students.add(new Student(4, "David", 2, "CE", "6543210987"));
        students.add(new Student(5, "Eve", 1, "CSE", "5432109876"));
        students.add(new Student(6, "Frank", 3, "ECE", "4321098765"));
        students.add(new Student(7, "Grace", 2, "ME", "3210987654"));
        students.add(new Student(8, "Hannah", 1, "CE", "2109876543"));
        students.add(new Student(9, "Ivy", 3, "CSE", "1098765432"));
        students.add(new Student(10, "Jack", 2, "ECE", "9988776655"));
    }

    private void showAllStudents() {
        students.sort(Comparator.comparingInt(Student::getRollNo));
        tableModel.setRowCount(0);
        for (Student s : students) {
            tableModel.addRow(new Object[]{s.getRollNo(), s.getName(), s.getYear(), s.getBranch(), s.getPhoneNo()});
        }
    }

    private void searchStudent() {
        String input = JOptionPane.showInputDialog(this, "Enter roll number to search:");
        if (input == null) return;
        try {
            int roll = Integer.parseInt(input);
            Student s = students.stream().filter(st -> st.getRollNo() == roll).findFirst().orElse(null);
            if (s != null) {
                JOptionPane.showMessageDialog(this, "Found:\n" + s.getRollNo() + " " + s.getName());
            } else {
                JOptionPane.showMessageDialog(this, "Student not found!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void addStudent() {
        try {
            int rollNo = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter roll number:"));
            if (students.stream().anyMatch(s -> s.getRollNo() == rollNo)) {
                JOptionPane.showMessageDialog(this, "Roll number exists!");
                return;
            }
            String name = JOptionPane.showInputDialog(this, "Enter name:");
            int year = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter year:"));
            String branch = JOptionPane.showInputDialog(this, "Enter branch:");
            String phoneNo = JOptionPane.showInputDialog(this, "Enter phone:");
            students.add(new Student(rollNo, name, year, branch, phoneNo));
            showAllStudents();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student to delete!");
            return;
        }
        int rollNo = (int) tableModel.getValueAt(row, 0);
        students.removeIf(s -> s.getRollNo() == rollNo);
        showAllStudents();
        JOptionPane.showMessageDialog(this, "Student deleted!");
    }

    private void openStudentWindow(boolean forEdit) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student!");
            return;
        }
        Student s = students.get(row);
        JFrame studentWindow = new JFrame("Student Details - " + s.getName());
        studentWindow.setSize(400, 400);
        studentWindow.setLayout(new BorderLayout());

        // Info panel
        JPanel infoPanel = new JPanel(new GridLayout(5,2,5,5));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JTextField rollField = new JTextField(String.valueOf(s.getRollNo()));
        rollField.setEditable(false);
        JTextField nameField = new JTextField(s.getName());
        JTextField yearField = new JTextField(String.valueOf(s.getYear()));
        JTextField branchField = new JTextField(s.getBranch());
        JTextField phoneField = new JTextField(s.getPhoneNo());

        infoPanel.add(new JLabel("Roll No:")); infoPanel.add(rollField);
        infoPanel.add(new JLabel("Name:")); infoPanel.add(nameField);
        infoPanel.add(new JLabel("Year:")); infoPanel.add(yearField);
        infoPanel.add(new JLabel("Branch:")); infoPanel.add(branchField);
        infoPanel.add(new JLabel("Phone:")); infoPanel.add(phoneField);

        studentWindow.add(infoPanel, BorderLayout.CENTER);

        // Documents panel
        JPanel docPanel = new JPanel(new BorderLayout());
        DefaultListModel<String> docListModel = new DefaultListModel<>();
        s.getDocuments().forEach(docListModel::addElement);
        JList<String> docList = new JList<>(docListModel);
        JScrollPane docScroll = new JScrollPane(docList);
        docPanel.add(new JLabel("Documents:"), BorderLayout.NORTH);
        docPanel.add(docScroll, BorderLayout.CENTER);

        JButton addDocBtn = new JButton("Add Document");
        addDocBtn.addActionListener(ae -> {
            String doc = JOptionPane.showInputDialog(studentWindow, "Enter document name:");
            if (doc != null && !doc.trim().isEmpty()) {
                s.getDocuments().add(doc);
                docListModel.addElement(doc);
            }
        });

        docPanel.add(addDocBtn, BorderLayout.SOUTH);

        studentWindow.add(docPanel, BorderLayout.SOUTH);

        if (forEdit) {
            JButton saveBtn = new JButton("Save Changes");
            saveBtn.addActionListener(ae -> {
                try {
                    s.setName(nameField.getText());
                    s.setYear(Integer.parseInt(yearField.getText()));
                    s.setBranch(branchField.getText());
                    s.setPhoneNo(phoneField.getText());
                    showAllStudents();
                    JOptionPane.showMessageDialog(studentWindow, "Updated successfully!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(studentWindow, "Invalid input!");
                }
            });
            studentWindow.add(saveBtn, BorderLayout.NORTH);
        }

        studentWindow.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGUI().setVisible(true));
    }
}
