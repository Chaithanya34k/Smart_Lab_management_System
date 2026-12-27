import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

class Equipment {
    private int id;
    private String name;
    private String category;
    private String status;

    public Equipment(int id, String name, String category) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.status = "Available";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

public class SmartLabManagementGUI extends JFrame {

    ArrayList<Equipment> equipmentList = new ArrayList<>();
    DefaultTableModel tableModel;
    JTable table;

    int nextId = 1;

    JTextField nameField;
    JTextField categoryField;

    public SmartLabManagementGUI() {

        setTitle("Smart Lab Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Title
        JLabel title = new JLabel(
                "SMART LAB MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(title, BorderLayout.NORTH);

        // Table
        String[] columns = {
                "ID", "Equipment Name", "Category", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel();

        nameField = new JTextField(12);
        categoryField = new JTextField(12);

        JButton addButton = new JButton("Add Equipment");
        JButton issueButton = new JButton("Issue");
        JButton returnButton = new JButton("Return");
        JButton reportButton = new JButton("Report Issue");

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryField);

        inputPanel.add(addButton);
        inputPanel.add(issueButton);
        inputPanel.add(returnButton);
        inputPanel.add(reportButton);

        mainPanel.add(inputPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Sample equipment
        addSampleData();

        // Button actions
        addButton.addActionListener(e -> addEquipment());

        issueButton.addActionListener(e -> issueEquipment());

        returnButton.addActionListener(e -> returnEquipment());

        reportButton.addActionListener(e -> reportIssue());
    }

    // Add sample equipment
    private void addSampleData() {

        addEquipmentToList(
                new Equipment(nextId++, "Computer", "Computer Lab")
        );

        addEquipmentToList(
                new Equipment(nextId++, "Projector", "AV Equipment")
        );

        addEquipmentToList(
                new Equipment(nextId++, "Arduino Kit", "Electronics")
        );
    }

    // Add equipment
    private void addEquipment() {

        String name = nameField.getText().trim();
        String category = categoryField.getText().trim();

        if (name.isEmpty() || category.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter equipment name and category."
            );

            return;
        }

        Equipment equipment =
                new Equipment(nextId++, name, category);

        addEquipmentToList(equipment);

        nameField.setText("");
        categoryField.setText("");

        JOptionPane.showMessageDialog(
                this,
                "Equipment added successfully!"
        );
    }

    // Store equipment
    private void addEquipmentToList(Equipment equipment) {

        equipmentList.add(equipment);

        tableModel.addRow(new Object[]{
                equipment.getId(),
                equipment.getName(),
                equipment.getCategory(),
                equipment.getStatus()
        });
    }

    // Issue equipment
    private void issueEquipment() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select equipment from the table."
            );

            return;
        }

        Equipment equipment = equipmentList.get(row);

        if (equipment.getStatus().equals("Available")) {

            equipment.setStatus("Issued");

            updateTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Equipment issued successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Equipment cannot be issued.\nCurrent Status: "
                            + equipment.getStatus()
            );
        }
    }

    // Return equipment
    private void returnEquipment() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select equipment from the table."
            );

            return;
        }

        Equipment equipment = equipmentList.get(row);

        if (equipment.getStatus().equals("Issued")) {

            equipment.setStatus("Available");

            updateTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Equipment returned successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "This equipment is not currently issued."
            );
        }
    }

    // Report issue
    private void reportIssue() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select equipment from the table."
            );

            return;
        }

        Equipment equipment = equipmentList.get(row);

        String problem = JOptionPane.showInputDialog(
                this,
                "Enter the problem:"
        );

        if (problem == null || problem.trim().isEmpty()) {
            return;
        }

        equipment.setStatus("Under Maintenance");

        updateTable();

        JOptionPane.showMessageDialog(
                this,
                "Issue reported successfully!\n\n"
                        + "Problem: " + problem
                        + "\nStatus: Under Maintenance"
        );
    }

    // Refresh table
    private void updateTable() {

        tableModel.setRowCount(0);

        for (Equipment equipment : equipmentList) {

            tableModel.addRow(new Object[]{
                    equipment.getId(),
                    equipment.getName(),
                    equipment.getCategory(),
                    equipment.getStatus()
            });
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            SmartLabManagementGUI app =
                    new SmartLabManagementGUI();

            app.setVisible(true);
        });
    }
}