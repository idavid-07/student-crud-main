package studentregistration;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

/**
 * Main window: a students table, a live search box, a side form,
 * and the three CRUD buttons (Add / Save Edit / Delete).
 *
 * Student: David Hany (ID: 2431034)
 */
public class StudentDashboard extends JFrame {

    private static final Color NAVY = new Color(0x1D, 0x2A, 0x5A);
    private static final Color TEAL = new Color(0x0E, 0x7C, 0x86);
    private static final Color GREEN = new Color(0x1E, 0x9E, 0x57);
    private static final Color RED = new Color(0xD6, 0x45, 0x45);
    private static final Color LIGHT = new Color(0xEE, 0xF2, 0xF8);

    private final StudentStore store = new StudentStore();
    private final DefaultTableModel model;
    private final JTable table;
    private final TableRowSorter<DefaultTableModel> sorter;

    private final JTextField searchField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField ageField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JTextField phoneField = new JTextField();
    private final JLabel statusLabel = new JLabel();

    /** List index currently loaded into the form for editing, or -1. */
    private int editingIndex = -1;

    public StudentDashboard() {
        super("Student Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1020, 620);
        setMinimumSize(new Dimension(880, 540));
        setLocationRelativeTo(null);

        String[] columns = {"ID", "Name", "Age", "Email", "Phone"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // edits happen through the form, not the cells
            }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        int[] widths = {90, 210, 60, 230, 130};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedIntoForm();
            }
        });

        setContentPane(buildContent());
        refreshTable();
        setVisible(true);
    }

    // ------------------------------------------------------------------ UI

    private JPanel buildContent() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        root.setBackground(Color.WHITE);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(new JScrollPane(table), BorderLayout.CENTER);
        root.add(buildSidePanel(), BorderLayout.EAST);
        root.add(statusLabel, BorderLayout.SOUTH);
        return root;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout(12, 0));
        JLabel welcome = new JLabel("Welcome, David Hany");
        welcome.setFont(new Font("SansSerif", Font.BOLD, 20));
        welcome.setForeground(NAVY);
        JLabel title = new JLabel("Student CRUD System");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(TEAL);
        header.add(welcome, BorderLayout.WEST);
        header.add(title, BorderLayout.EAST);

        JPanel searchBar = new JPanel(new BorderLayout(8, 0));
        searchBar.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        searchBar.add(new JLabel("Search:"), BorderLayout.WEST);
        searchField.setToolTipText("Type a name, email, or ID to filter the table");
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { applyFilter(); }
            public void removeUpdate(DocumentEvent e) { applyFilter(); }
            public void changedUpdate(DocumentEvent e) { applyFilter(); }
        });
        searchBar.add(searchField, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(header, BorderLayout.NORTH);
        wrapper.add(searchBar, BorderLayout.SOUTH);
        return wrapper;
    }

    private JPanel buildSidePanel() {
        JPanel side = new JPanel(new BorderLayout(0, 12));
        side.setPreferredSize(new Dimension(280, 0));
        side.setBackground(LIGHT);
        side.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JLabel formTitle = new JLabel("Student Details", SwingConstants.CENTER);
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        formTitle.setForeground(NAVY);
        side.add(formTitle, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(4, 0, 4, 0);
        String[] labels = {"Name", "Age", "Email", "Phone"};
        JTextField[] fields = {nameField, ageField, emailField, phoneField};
        for (int i = 0; i < labels.length; i++) {
            c.gridy = i * 2;
            form.add(new JLabel(labels[i]), c);
            c.gridy = i * 2 + 1;
            form.add(fields[i], c);
        }
        side.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(4, 1, 0, 8));
        buttons.setOpaque(false);
        buttons.add(makeButton("Add New Student", TEAL, this::addStudent));
        buttons.add(makeButton("Save Edit", GREEN, this::editStudent));
        buttons.add(makeButton("Delete Selected", RED, this::deleteStudent));
        buttons.add(makeButton("Clear Form", Color.GRAY, this::clearForm));
        side.add(buttons, BorderLayout.SOUTH);
        return side;
    }

    private JButton makeButton(String text, Color bg, Runnable action) {
        JButton button = new JButton(text);
        button.setBackground(bg);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.addActionListener(e -> action.run());
        return button;
    }

    // ------------------------------------------------------------- Actions

    private void addStudent() {
        FormData data = readForm();
        if (data == null) {
            return;
        }
        Student created = store.add(data.name(), data.age(), data.email(), data.phone());
        refreshTable();
        clearForm();
        setStatus("Added student #" + created.id() + " (" + created.name() + ").");
    }

    private void editStudent() {
        if (editingIndex < 0) {
            warn("Select a student from the table first, then edit the form and press Save Edit.");
            return;
        }
        FormData data = readForm();
        if (data == null) {
            return;
        }
        store.update(editingIndex, data.name(), data.age(), data.email(), data.phone());
        refreshTable();
        setStatus("Student updated successfully.");
        clearForm();
    }

    private void deleteStudent() {
        int index = selectedStoreIndex();
        if (index < 0) {
            warn("Select a student from the table first.");
            return;
        }
        Student target = store.all().get(index);
        int answer = JOptionPane.showConfirmDialog(this,
                "Delete " + target.name() + " (ID " + target.id() + ")?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (answer == JOptionPane.YES_OPTION) {
            store.remove(index);
            refreshTable();
            clearForm();
            setStatus("Deleted " + target.name() + ".");
        }
    }

    // ------------------------------------------------------------- Helpers

    private record FormData(String name, int age, String email, String phone) {
    }

    private FormData readForm() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            warn("Please fill in all fields.");
            return null;
        }
        int age;
        try {
            age = Integer.parseInt(ageText);
            if (age < 5 || age > 100) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            warn("Age must be a whole number between 5 and 100.");
            return null;
        }
        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            warn("Please enter a valid email address, e.g. name@example.com.");
            return null;
        }
        if (!phone.matches("^[0-9+\\s-]{7,15}$")) {
            warn("Phone must contain 7 to 15 digits.");
            return null;
        }
        return new FormData(name, age, email, phone);
    }

    private int selectedStoreIndex() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            return -1;
        }
        int modelRow = table.convertRowIndexToModel(viewRow);
        int id = (int) model.getValueAt(modelRow, 0);
        for (int i = 0; i < store.all().size(); i++) {
            if (store.all().get(i).id() == id) {
                return i;
            }
        }
        return -1;
    }

    private void loadSelectedIntoForm() {
        int index = selectedStoreIndex();
        editingIndex = index;
        if (index < 0) {
            return;
        }
        Student s = store.all().get(index);
        nameField.setText(s.name());
        ageField.setText(String.valueOf(s.age()));
        emailField.setText(s.email());
        phoneField.setText(s.phone());
        setStatus("Selected " + s.name() + " (ID " + s.id() + ").");
    }

    private void clearForm() {
        editingIndex = -1;
        nameField.setText("");
        ageField.setText("");
        emailField.setText("");
        phoneField.setText("");
        table.clearSelection();
        nameField.requestFocusInWindow();
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Student s : store.all()) {
            model.addRow(new Object[]{s.id(), s.name(), s.age(), s.email(), s.phone()});
        }
        setStatus("Total students: " + store.size());
    }

    private void applyFilter() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text)));
        }
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
    }

    private void warn(String message) {
        JOptionPane.showMessageDialog(this, message, "Check Input",
                JOptionPane.WARNING_MESSAGE);
    }
}