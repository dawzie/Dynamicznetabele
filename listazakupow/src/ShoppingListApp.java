import javax.swing.*;

public class ShoppingListApp extends JFrame {

    private JPanel mainPanel;
    private JTextField itemInput;
    private JButton addButton;
    private JList<String> itemsList;
    private JButton deleteButton;
    private DefaultListModel<String> listModel;

    public ShoppingListApp() {
        setContentPane(mainPanel);
        setTitle("Lista Zakupów");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);

        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

        addButton.addActionListener(e -> {
            String text = itemInput.getText();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();
            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ShoppingListApp().setVisible(true);
        });
    }
}