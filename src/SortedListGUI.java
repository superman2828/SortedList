import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SortedListGUI extends JFrame implements ActionListener {

    private JTextField inputField;
    private JButton addButton;
    private JButton searchButton;
    private JTextArea outputArea;

    private SortedList sortedList;

    public SortedListGUI() {

        sortedList = new SortedList();

        setTitle("Sorted List Binary Search");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inputField = new JTextField(15);

        addButton = new JButton("Add String");
        searchButton = new JButton("Search");

        addButton.addActionListener(this);
        searchButton.addActionListener(this);

        outputArea = new JTextArea(15,40);
        outputArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(outputArea);

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter String:"));
        topPanel.add(inputField);
        topPanel.add(addButton);
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String text = inputField.getText().trim();

        if (text.length() == 0)
            return;

        if (e.getSource() == addButton) {

            sortedList.add(text);

            outputArea.append("Added: " + text + "\n");
            outputArea.append("Current List:\n");
            outputArea.append(sortedList.toString());
            outputArea.append("---------------------\n");

        }

        if (e.getSource() == searchButton) {

            int result = sortedList.search(text);

            if (result >= 0) {

                outputArea.append("Found \"" + text + "\" at index " + result + "\n");

            } else {

                int location = -(result + 1);
                outputArea.append("\"" + text + "\" not found.\n");
                outputArea.append("Would be inserted at index: " + location + "\n");

            }

            outputArea.append("---------------------\n");

        }

        inputField.setText("");
    }

    public static void main(String[] args) {

        new SortedListGUI();
    }
}