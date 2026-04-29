import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TodoApp extends JFrame {

    private JTextField taskInput;
    private JButton addButton;
    private JList<String> taskList;
    private JButton deleteButton;
    private JLabel counterLabel;
    private DefaultListModel<String> listModel;

    public TodoApp() {
        setTitle("Menedżer Zadań");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLayout(new BorderLayout(5, 5));

        listModel = new DefaultListModel<>();
        taskInput = new JTextField();
        addButton = new JButton("Dodaj");
        taskList = new JList<>(listModel);
        deleteButton = new JButton("Usuń zaznaczone");
        counterLabel = new JLabel("Liczba zadań: 0");

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(taskInput, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(deleteButton, BorderLayout.CENTER);
        bottomPanel.add(counterLabel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(taskList), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addTask());

        taskInput.addActionListener(e -> addTask());

        deleteButton.addActionListener(e -> {
            int[] selectedIndices = taskList.getSelectedIndices();
            if (selectedIndices.length > 0) {
                for (int i = selectedIndices.length - 1; i >= 0; i--) {
                    listModel.remove(selectedIndices[i]);
                }
                updateCounter();
            }
        });

        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int selectedIndex = taskList.getSelectedIndex();
                    if (selectedIndex != -1) {
                        listModel.remove(selectedIndex);
                        updateCounter();
                    }
                }
            }
        });
    }

    private void addTask() {
        String text = taskInput.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Zadanie nie może być puste!", "Błąd", JOptionPane.ERROR_MESSAGE);
        } else {
            listModel.addElement(text);
            taskInput.setText("");
            updateCounter();
        }
    }

    private void updateCounter() {
        counterLabel.setText("Liczba zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TodoApp().setVisible(true);
        });
    }
}