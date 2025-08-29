package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.text.NumberFormat;
import java.text.DecimalFormat;

public class AppView {
    private final JFrame frame = new JFrame("Demo");

    private final String[] columns = {"City", "Name", "Num"};
    private final Object[][] data = {{"Radomir", "Ivo", 4.151}, {"Pernik", "Ivan", 1.2415}};
    private final DefaultTableModel model = new DefaultTableModel(data, columns);

    private final JTable table = new JTable(model) {
        Color alt = Color.LIGHT_GRAY;
        Color base = Color.WHITE;

        @Override
        public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
            Component c = super.prepareRenderer(renderer, row, column);
            if (isRowSelected(row)) {
                return c;
            }
            c.setBackground((row % 2 == 0) ? alt : base);
            return c;
        }
    };

    private final JButton deleteButton = new JButton("Delete");

    private final JPanel formPanel = new JPanel();
    private final JTextField cityField = new JTextField(10);
    private final JTextField nameField = new JTextField(10);
    private final JFormattedTextField numField;
    private final JButton addButton = new JButton("Add");

    private final JButton exportToFileButton = new JButton("Export to File");
    private final JButton importToTableButton = new JButton("Import to Table");
    private final JButton exportToPdfButton = new JButton("Export to PDF");
    private final JButton printButton = new JButton("Print");

    private final JScrollPane scrollPane = new JScrollPane(table);
    private final JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    public AppView() {
        NumberFormat format = NumberFormat.getNumberInstance();
        format.setMaximumFractionDigits(2);
        format.setMinimumFractionDigits(2);
        numField = new JFormattedTextField(format);
        numField.setColumns(10);

        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(JLabel.LEFT);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer(){
            private final DecimalFormat df = new DecimalFormat("#0.00");

            @Override
            public void setValue(Object value) {
                if (value instanceof Number) {
                    value = df.format(((Number) value).doubleValue());
                }
                super.setValue(value);
            }
        };
        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);

        table.getColumnModel().getColumn(0).setCellRenderer(leftRenderer);
        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(2).setCellRenderer(rightRenderer);

        formPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        formPanel.setBackground(Color.PINK);
        formPanel.add(cityField);
        formPanel.add(nameField);
        formPanel.add(numField);
        formPanel.add(addButton);

        bottomPanel.add(formPanel);
        bottomPanel.add(deleteButton);
        bottomPanel.add(exportToFileButton);
        bottomPanel.add(importToTableButton);
        bottomPanel.add(exportToPdfButton);
        bottomPanel.add(printButton);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setVisible(true);
    }

    public JFrame getFrame() { return frame; }
    public JTable getTable() { return table; }
    public DefaultTableModel getModel() { return model; }
    public JTextField getCityField() { return cityField; }
    public JTextField getNameField() { return nameField; }
    public JFormattedTextField getNumField() { return numField; }
    public JButton getAddButton() { return addButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getExportToFileButton() { return exportToFileButton; }
    public JButton getImportToTableButton() { return importToTableButton; }
    public JButton getExportToPdfButton() { return exportToPdfButton; }
    public JButton getPrintButton() { return printButton; }
}
