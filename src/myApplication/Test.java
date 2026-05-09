package myApplication;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import mybeans.Data;
import mybeans.DataSheet;
import mybeans.DataSheetChangeEvent;
import mybeans.DataSheetChangeListener;
import mybeans.DataSheetGraph;
import mybeans.DataSheetTable;
import xml.DataSheetToXML;
import xml.SAXRead;

public class Test extends JFrame {
    private static final long serialVersionUID = 1L;

    // Оголошення компонентів
    private DataSheet dataSheet;
    private DataSheetTable dataSheetTable;
    private DataSheetGraph dataSheetGraph;
    private final JFileChooser fileChooser = new JFileChooser();

    public Test() {
        setTitle("Приклад JavaBeans");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Ініціалізація початкового порожнього сховища
        dataSheet = new DataSheet();
        dataSheet.addDataItem(new Data());

        // Створення та налаштування графіка (Схід)
        dataSheetGraph = new DataSheetGraph();
        dataSheetGraph.setPreferredSize(new Dimension(300, 400));
        dataSheetGraph.setDataSheet(dataSheet);
        add(dataSheetGraph, BorderLayout.EAST);

        // Створення та налаштування таблиці (Захід)
        dataSheetTable = new DataSheetTable();
        dataSheetTable.setPreferredSize(new Dimension(300, 400));
        dataSheetTable.getTableModel().setDataSheet(dataSheet);

        // Зв'язування подій таблиці з оновленням графіка
        dataSheetTable.getTableModel().addDataSheetChangeListener(new DataSheetChangeListener() {
            public void dataChanged(DataSheetChangeEvent e) {
                dataSheetGraph.revalidate();
                dataSheetGraph.repaint();
            }
        });

        add(dataSheetTable, BorderLayout.WEST);

        // Панель управління (Південь)
        JPanel panel = new JPanel();

        JButton readButton = new JButton("Відкрити");
        JButton saveButton = new JButton("Зберегти");
        JButton clearButton = new JButton("Очистити");
        JButton exitButton = new JButton("Завершити");

        panel.add(readButton);
        panel.add(saveButton);
        panel.add(clearButton);
        panel.add(exitButton);

        add(panel, BorderLayout.SOUTH);

        // Налаштування FileChooser
        fileChooser.setCurrentDirectory(new File("."));

        // Обробник: Завершити
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                dispose();
            }
        });

        // Обробник: Очистити
        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dataSheet = new DataSheet();
                dataSheet.addDataItem(new Data());

                dataSheetTable.getTableModel().setDataSheet(dataSheet);
                dataSheetTable.revalidate();

                dataSheetGraph.setDataSheet(dataSheet);
            }
        });

        // Обробник: Зберегти
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (JFileChooser.APPROVE_OPTION == fileChooser.showSaveDialog(null)) {

                    String fileName = fileChooser.getSelectedFile().getPath();

                    // Додаємо розширення .xml, якщо його немає
                    if (!fileName.toLowerCase().endsWith(".xml")) {
                        fileName += ".xml";
                    }

                    DataSheetToXML.saveXMLDoc(
                            DataSheetToXML.createDataSheetDOM(dataSheet),
                            fileName
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            "File " + fileName.trim() + " saved!",
                            "Результати збережені",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });

        // Обробник: Відкрити
        readButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (JFileChooser.APPROVE_OPTION == fileChooser.showOpenDialog(null)) {

                    String fileName = fileChooser.getSelectedFile().getPath();

                    dataSheet = SAXRead.XMLReadData(fileName);

                    dataSheetTable.getTableModel().setDataSheet(dataSheet);
                    dataSheetTable.revalidate();

                    dataSheetGraph.setDataSheet(dataSheet);
                }
            }
        });

        pack(); // Підганяє розмір вікна під компоненти
        setLocationRelativeTo(null); // Центрує вікно на екрані Mac
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Test frame = new Test();
            frame.setVisible(true);
        });
    }
}