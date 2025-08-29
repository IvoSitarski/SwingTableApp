package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.io.*;
import java.text.MessageFormat;

import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;

public class AppController {
    private final AppView view;

    public AppController(AppView view) {
        this.view = view;
    }

    public void start() {
        view.getDeleteButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTable table = view.getTable();
                if (table.getSelectedRow() != -1) {
                    view.getModel().removeRow(table.getSelectedRow());
                    JOptionPane.showMessageDialog(view.getFrame(), "Deleted Row");
                }
            }
        });

        view.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.getModel().addRow(new Object[]{
                        view.getCityField().getText(),
                        view.getNameField().getText(),
                        view.getNumField().getValue()
                });
                JOptionPane.showMessageDialog(view.getFrame(), "Added Row");
            }
        });

        view.getExportToFileButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    File file = new File("C:\\Users\\Darth Vader\\OneDrive - Technical University of Sofia\\Desktop\\newFile.txt");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file.getAbsoluteFile());
                    BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

                    for (int i = 0; i < view.getModel().getRowCount(); i++) {
                        for (int j = 0; j < view.getModel().getColumnCount(); j++) {
                            bufferedWriter.write(view.getModel().getValueAt(i, j).toString() + " ");
                        }
                        bufferedWriter.newLine();
                    }
                    bufferedWriter.close();
                    fileWriter.close();
                    JOptionPane.showMessageDialog(view.getFrame(), "Exported to file");
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        view.getImportToTableButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton importBtn = view.getImportToTableButton();
                if (e.getSource() == importBtn) {
                    JFileChooser fileChooser = new JFileChooser();
                    fileChooser.showOpenDialog(null);
                    if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                        File file = fileChooser.getSelectedFile();
                        try {
                            BufferedReader reader = new BufferedReader(new FileReader(file));
                            String line = reader.readLine();

                            while (line != null) {
                                String[] tokens = line.split(" ");
                                view.getModel().addRow(new Object[]{tokens[0], tokens[1], Double.parseDouble(tokens[2])});
                                line = reader.readLine();
                            }
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
            }
        });

        view.getExportToPdfButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    File out = new File("C:\\Users\\Darth Vader\\OneDrive - Technical University of Sofia\\Desktop\\table.pdf");

                    PdfWriter writer = new PdfWriter(out);
                    PdfDocument pdf = new PdfDocument(writer);
                    Document doc = new Document(pdf);

                    PdfFont font = PdfFontFactory.createFont();

                    Table pdfTable = new Table(view.getTable().getColumnCount()).useAllAvailableWidth();

                    for (int j = 0; j < view.getTable().getColumnCount(); j++) {
                        pdfTable.addHeaderCell(new Cell().add(
                                new Paragraph(view.getTable().getColumnName(j)).setFont(font)
                        ));
                    }

                    for (int i = 0; i < view.getTable().getRowCount(); i++) {
                        for (int j = 0; j < view.getTable().getColumnCount(); j++) {
                            Object val = view.getTable().getValueAt(i, j);
                            String text = (val == null ? "" : val.toString());
                            pdfTable.addCell(new Cell().add(new Paragraph(text).setFont(font)));
                        }
                    }

                    doc.add(pdfTable);
                    doc.close();

                    JOptionPane.showMessageDialog(view.getFrame(), "PDF файлът е записан:\n" + out.getAbsolutePath());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        view.getPrintButton().addActionListener(e -> {
            try {
                MessageFormat header = new MessageFormat("Съдържание на таблицата");
                MessageFormat footer = new MessageFormat("Страница {0}");
                view.getTable().print(JTable.PrintMode.FIT_WIDTH, header, footer);
            } catch (PrinterException ex) {
                ex.printStackTrace();
            }
        });
    }
}

