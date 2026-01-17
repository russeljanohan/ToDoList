package ui;

import controller.TaskManager;
import model.Task;
import javax.swing.*;
import java.awt.*;

public class TaskForm extends JDialog {
    public TaskForm(MainWindow parent, TaskManager manager) {
        super(parent, "Add Task", true);
        setSize(600, 350);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(5, 2, 5, 10));

        JTextField txtTaskId = new JTextField(
                String.valueOf(manager.generateTaskId())
        );
        txtTaskId.setEditable(false);

        JTextField txtTaskName = new JTextField();
        JTextArea txtTaskDesc = new JTextArea();

        JComboBox<String> cbStatus = new JComboBox<>(
                new String[]{"NOT STARTED", "ONGOING", "DONE"}
        );

        JButton btnSave = new JButton("Save Task");

        btnSave.addActionListener(e -> {
            if (txtTaskName.getText().isEmpty() || txtTaskDesc.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Task task = new Task(
                    Integer.parseInt(txtTaskId.getText()),
                    txtTaskName.getText(),
                    txtTaskDesc.getText(),
                    cbStatus.getSelectedItem().toString()
            );

            manager.addTask(task);
            parent.updateTable();
            dispose();
        });

        add(new JLabel("  Task ID:"));
        add(txtTaskId);
        add(new JLabel("  Task Name:"));
        add(txtTaskName);
        add(new JLabel("  Task Description:"));
        add(new JScrollPane(txtTaskDesc));
        add(new JLabel("  Status:"));
        add(cbStatus);
        add(new JLabel());
        add(btnSave);
    }
}
