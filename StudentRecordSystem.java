import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentRecordSystem extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField courseField;
    private JTextField yearField;

    private DefaultTableModel model;
    private JTable table;

    public StudentRecordSystem() {
        setTitle("Student Record System");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));

        formPanel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        formPanel.add(courseField);

        formPanel.add(new JLabel("Year Level:"));
        yearField = new JTextField();
        formPanel.add(yearField);

        // Buttons
        JButton addButton = new JButton("Add");
        JButton deleteButton = new JButton("Delete");

        formPanel.add(addButton);
        formPanel.add(deleteButton);

        // Table
        String[] columns = {"Student ID", "Name", "Course", "Year Level"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student Records"));

        // Add Button Function
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addStudent();
            }
        });

        // Delete Button Function
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteStudent();
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);
    }

    private void addStudent() {
        String id = idField.getText();
        String name = nameField.getText();
        String course = courseField.getText();
        String year = yearField.getText();

        if (id.isEmpty() || name.isEmpty() || course.isEmpty() || year.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        model.addRow(new Object[]{id, name, course, year});

        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        yearField.setText("");
    }

    private void deleteStudent() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow != -1) {
            model.removeRow(selectedRow);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a record to delete.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new StudentRecordSystem().setVisible(true);
            }
        });
    }
}
