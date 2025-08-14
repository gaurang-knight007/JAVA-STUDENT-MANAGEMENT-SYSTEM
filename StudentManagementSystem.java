import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileOutputStream;
import java.util.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

class Student {
    private int rollNo;
    private String name;
    private int year;
    private String branch;
    private String phoneNo;
    private java.util.List<File> documents;

    public Student(int rollNo, String name, int year, String branch, String phoneNo) {
        this.rollNo = rollNo;
        this.name = name;
        this.year = year;
        this.branch = branch;
        this.phoneNo = phoneNo;
        this.documents = new ArrayList<>();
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
    public java.util.List<File> getDocuments() { return documents; }
}

public class StudentManagementSystem extends JFrame {

    private DefaultTableModel tableModel;
    private JTable table;
    private java.util.List<Student> students = new ArrayList<>();

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top panel (navbar)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(30, 144, 255));
        topPanel.setPreferredSize(new Dimension(900, 60));

        // Logo with scaling
        // Logo with scaling
        ImageIcon originalLogo = new ImageIcon("logo.png");
        java.awt.Image scaledLogo = originalLogo.getImage().getScaledInstance(50, 50, java.awt.Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        topPanel.add(logoLabel, BorderLayout.WEST);


        // Title
        JLabel title = new JLabel("Student Management System", JLabel.CENTER);
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        topPanel.add(title, BorderLayout.CENTER);

        // Exit button
        JButton exitBtn = new JButton("Exit");
        exitBtn.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
        exitBtn.addActionListener(e -> System.exit(0));
        JPanel exitPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        exitPanel.setOpaque(false);
        exitPanel.add(exitBtn);
        topPanel.add(exitPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"Roll No", "Name", "Year", "Branch", "Phone"};
        tableModel = new DefaultTableModel(columns,0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addBtn = new JButton("Add Student");
        JButton editBtn = new JButton("Edit Student");
        JButton deleteBtn = new JButton("Delete Student");
        JButton docBtn = new JButton("Manage Documents");
        JButton reportBtn = new JButton("Generate Report");
        JButton searchBtn = new JButton("Search Students");
        JButton sortBtn = new JButton("Sort Students");
        JButton refreshBtn = new JButton("Refresh");

        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(docBtn);
        buttonPanel.add(reportBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(sortBtn);
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        addDefaultStudents();
        refreshTable();

        // Button actions
        addBtn.addActionListener(e -> openStudentForm(null));
        editBtn.addActionListener(e -> {
            Student s = getSelectedStudent();
            if(s!=null) openStudentForm(s);
        });
        deleteBtn.addActionListener(e -> deleteStudent());
        docBtn.addActionListener(e -> {
            Student s = getSelectedStudent();
            if(s!=null) openDocumentManager(s);
        });
        reportBtn.addActionListener(e -> generateReport());
        searchBtn.addActionListener(e -> searchStudents());
        sortBtn.addActionListener(e -> sortStudents());
        refreshBtn.addActionListener(e -> refreshTable());
    }

    private void addDefaultStudents() {
        students.add(new Student(1,"Alice",1,"CSE","9876543210"));
        students.add(new Student(2,"Bob",2,"ECE","8765432109"));
        students.add(new Student(3,"Charlie",2,"ME","7654321098"));
        students.add(new Student(4,"Tango",1,"IT","7654321098"));
        students.add(new Student(5,"Alice",3,"ME","7654321098"));
        students.add(new Student(6,"Charlie",3,"IT","7654321098"));
        students.add(new Student(7,"Gaurang",4,"CSAI","7654321098"));
        students.add(new Student(8,"Nandini",4,"CSAIML","7654321098"));
        students.add(new Student(9,"Prakhar",4,"CSAI","7654321098"));
        students.add(new Student(10,"Pragya",4,"CSAIML","7654321098"));

    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for(Student s: students) {
            tableModel.addRow(new Object[]{s.getRollNo(), s.getName(), s.getYear(), s.getBranch(), s.getPhoneNo()});
        }
    }

    private Student getSelectedStudent() {
        int row = table.getSelectedRow();
        if(row==-1) { JOptionPane.showMessageDialog(this,"Select a student first!"); return null; }
        int roll = (int)table.getValueAt(row,0);
        return students.stream().filter(s->s.getRollNo()==roll).findFirst().orElse(null);
    }

    private void openStudentForm(Student s) {
        JFrame form = new JFrame(s==null?"Add Student":"Edit Student");
        form.setSize(400,350);
        form.setLayout(new GridLayout(6,2,10,10));
        form.setLocationRelativeTo(this);

        JLabel rollLabel = new JLabel("Roll No:");
        JTextField rollField = new JTextField();
        if(s!=null) rollField.setText(""+s.getRollNo());
        rollField.setEnabled(s==null);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        if(s!=null) nameField.setText(s.getName());

        JLabel yearLabel = new JLabel("Year:");
        JTextField yearField = new JTextField();
        if(s!=null) yearField.setText(""+s.getYear());

        JLabel branchLabel = new JLabel("Branch:");
        JTextField branchField = new JTextField();
        if(s!=null) branchField.setText(s.getBranch());

        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField();
        if(s!=null) phoneField.setText(s.getPhoneNo());

        JButton saveBtn = new JButton("Save");

        form.add(rollLabel); form.add(rollField);
        form.add(nameLabel); form.add(nameField);
        form.add(yearLabel); form.add(yearField);
        form.add(branchLabel); form.add(branchField);
        form.add(phoneLabel); form.add(phoneField);
        form.add(new JLabel()); form.add(saveBtn);

        saveBtn.addActionListener(e->{
            try {
                int roll = Integer.parseInt(rollField.getText());
                String name = nameField.getText();
                int year = Integer.parseInt(yearField.getText());
                String branch = branchField.getText();
                String phone = phoneField.getText();

                if(s==null){
                    if(students.stream().anyMatch(st->st.getRollNo()==roll)){
                        JOptionPane.showMessageDialog(form,"Roll No already exists!");
                        return;
                    }
                    students.add(new Student(roll,name,year,branch,phone));
                } else {
                    s.setName(name);
                    s.setYear(year);
                    s.setBranch(branch);
                    s.setPhoneNo(phone);
                }
                refreshTable();
                form.dispose();
            } catch(Exception ex){ JOptionPane.showMessageDialog(form,"Invalid input!"); }
        });

        form.setVisible(true);
    }

    private void openDocumentManager(Student s){
        JFrame docFrame = new JFrame("Documents for "+s.getName());
        docFrame.setSize(500,400);
        docFrame.setLocationRelativeTo(this);
        docFrame.setLayout(new BorderLayout());

        DefaultListModel<String> docListModel = new DefaultListModel<>();
        JList<String> docList = new JList<>(docListModel);
        JScrollPane scroll = new JScrollPane(docList);
        docFrame.add(scroll, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton addDoc = new JButton("Add Document");
        JButton removeDoc = new JButton("Remove Selected");
        btnPanel.add(addDoc); btnPanel.add(removeDoc);
        docFrame.add(btnPanel, BorderLayout.SOUTH);

        s.getDocuments().forEach(f->docListModel.addElement(f.getName()));

        addDoc.addActionListener(e->{
            JFileChooser chooser = new JFileChooser();
            chooser.setMultiSelectionEnabled(true);
            int res = chooser.showOpenDialog(docFrame);
            if(res==JFileChooser.APPROVE_OPTION){
                for(File f: chooser.getSelectedFiles()){
                    s.getDocuments().add(f);
                    docListModel.addElement(f.getName());
                }
            }
        });

        removeDoc.addActionListener(e->{
            int idx = docList.getSelectedIndex();
            if(idx!=-1){
                s.getDocuments().remove(idx);
                docListModel.remove(idx);
            }
        });

        docFrame.setVisible(true);
    }

    private void generateReport(){
        Student s = getSelectedStudent();
        if(s==null) return;

        JTextArea notesArea = new JTextArea(10,30);
        int res = JOptionPane.showConfirmDialog(this,new JScrollPane(notesArea),"Add Notes for Report",JOptionPane.OK_CANCEL_OPTION);
        if(res==JOptionPane.CANCEL_OPTION) return;

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Report as PDF");
        if(chooser.showSaveDialog(this)!=JFileChooser.APPROVE_OPTION) return;

        try {
            Document doc = new Document();
            PdfWriter.getInstance(doc,new FileOutputStream(chooser.getSelectedFile()+".pdf"));
            doc.open();
            doc.add(new Paragraph("Student Report",FontFactory.getFont(FontFactory.HELVETICA_BOLD,20)));
            doc.add(new Paragraph("Name: "+s.getName()));
            doc.add(new Paragraph("Roll No: "+s.getRollNo()));
            doc.add(new Paragraph("Branch: "+s.getBranch()));
            doc.add(new Paragraph("Year: "+s.getYear()));
            doc.add(new Paragraph("Phone: "+s.getPhoneNo()));
            doc.add(new Paragraph("Notes: "+notesArea.getText()));
            doc.add(new Paragraph("Documents:"));
            for(File f: s.getDocuments()) doc.add(new Paragraph(f.getName()));
            doc.close();
            JOptionPane.showMessageDialog(this,"Report Generated Successfully!");
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,"Error generating report!");
            ex.printStackTrace();
        }
    }

    private void searchStudents() {
        String[] options = {"Roll No","Name","Year","Branch"};
        String choice = (String) JOptionPane.showInputDialog(this,"Select search type:","Search",JOptionPane.QUESTION_MESSAGE,null,options,options[0]);
        if(choice==null) return;

        String input = JOptionPane.showInputDialog(this,"Enter "+choice+":");
        if(input==null || input.isEmpty()) return;

        java.util.List<Student> result = new ArrayList<>();
        switch(choice){
            case "Roll No":
                try{
                    int roll = Integer.parseInt(input);
                    students.stream().filter(s->s.getRollNo()==roll).forEach(result::add);
                }catch(Exception e){}
                break;
            case "Name":
                students.stream().filter(s->s.getName().equalsIgnoreCase(input)).forEach(result::add);
                break;
            case "Year":
                try{
                    int year = Integer.parseInt(input);
                    students.stream().filter(s->s.getYear()==year).forEach(result::add);
                }catch(Exception e){}
                break;
            case "Branch":
                students.stream().filter(s->s.getBranch().equalsIgnoreCase(input)).forEach(result::add);
                break;
        }

        if(result.isEmpty()){ JOptionPane.showMessageDialog(this,"No student found!"); return; }
        tableModel.setRowCount(0);
        for(Student s: result){
            tableModel.addRow(new Object[]{s.getRollNo(),s.getName(),s.getYear(),s.getBranch(),s.getPhoneNo()});
        }
    }

    private void sortStudents() {
        String[] options = {"Name","Year","Branch"};
        String choice = (String) JOptionPane.showInputDialog(this,"Select sort type:","Sort",JOptionPane.QUESTION_MESSAGE,null,options,options[0]);
        if(choice==null) return;

        switch(choice){
            case "Name": students.sort(Comparator.comparing(Student::getName)); break;
            case "Year": students.sort(Comparator.comparingInt(Student::getYear)); break;
            case "Branch": students.sort(Comparator.comparing(Student::getBranch)); break;
        }
        refreshTable();
    }

    private void deleteStudent(){
        Student s = getSelectedStudent();
        if(s==null) return;
        if(JOptionPane.showConfirmDialog(this,"Delete "+s.getName()+"?")==JOptionPane.YES_OPTION){
            students.remove(s);
            refreshTable();
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(()->new StudentManagementSystem().setVisible(true));
    }
}
