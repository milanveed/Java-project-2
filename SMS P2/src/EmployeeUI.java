import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EmployeeUI extends JFrame {

    JTextField nameField, deptField, salaryField;
    JTextArea display;
    EmployeeDAO dao = new EmployeeDAO();

    public EmployeeUI() {
        setTitle("Employee Management System");
        setSize(550, 500);
        setLayout(new FlowLayout());

        nameField = new JTextField(15);
        deptField = new JTextField(15);
        salaryField = new JTextField(15);

        JButton addBtn = new JButton("Add Employee");
        JButton viewBtn = new JButton("View Employees");
        JButton deleteBtn = new JButton("Delete Employee");

        display = new JTextArea(15, 45);

        add(new JLabel("Name")); add(nameField);
        add(new JLabel("Department")); add(deptField);
        add(new JLabel("Salary")); add(salaryField);

        add(addBtn); add(viewBtn); add(deleteBtn);
        add(new JScrollPane(display));

        // ADD
        addBtn.addActionListener(e -> {
            dao.addEmployee(new Employee(
                nameField.getText(),
                deptField.getText(),
                Double.parseDouble(salaryField.getText())
            ));
            display.setText("Employee Added!");
        });

        // VIEW
        viewBtn.addActionListener(e -> {
            List<Employee> list = dao.getEmployees();
            StringBuilder sb = new StringBuilder();
            for (Employee emp : list) {
                sb.append(emp.getId()).append(" | ")
                  .append(emp.getName()).append(" | ")
                  .append(emp.getDepartment()).append(" | ₹")
                  .append(emp.getSalary()).append("\n");
            }
            display.setText(sb.toString());
        });

        // DELETE
        deleteBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Employee ID:");
            dao.deleteEmployee(Integer.parseInt(id));
            display.setText("Employee Deleted!");
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new EmployeeUI();
    }
}