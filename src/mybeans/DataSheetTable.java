package mybeans;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ScrollPaneConstants;

public class DataSheetTable extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable table;
    private DataSheetTableModel tableModel;
    private JButton addButton;
    private JButton delButton;

    public DataSheetTable() {
        // Налаштування головної панелі
        setLayout(new BorderLayout());

        // Ініціалізація моделі та таблиці
        tableModel = new DataSheetTableModel();
        table = new JTable();
        table.setModel(tableModel);

        // Налаштування панелі прокрутки
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane, BorderLayout.CENTER);

        // Панель з кнопками
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 5));
        addButton = new JButton("Add (+)");
        delButton = new JButton("Del (-)");
        panelButtons.add(addButton);
        panelButtons.add(delButton);
        add(panelButtons, BorderLayout.SOUTH);

        // Обробник кнопки Add (+)
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tableModel.setRowCount(tableModel.getRowCount() + 1);
                tableModel.getDataSheet().addDataItem(new Data());
                table.revalidate();
                tableModel.fireDataSheetChange();
            }
        });

        // Обробник кнопки Del (-)
        delButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (tableModel.getRowCount() > 1) {
                    tableModel.setRowCount(tableModel.getRowCount() - 1);
                    tableModel.getDataSheet().removeDataItem(tableModel.getDataSheet().size() - 1);
                    table.revalidate();
                    tableModel.fireDataSheetChange();
                } else {
                    // Якщо залишається 1 рядок, просто очищаємо його
                    tableModel.getDataSheet().getDataItem(0).setDate("");
                    tableModel.getDataSheet().getDataItem(0).setX(0);
                    tableModel.getDataSheet().getDataItem(0).setY(0);
                    table.revalidate();
                    table.repaint();
                    tableModel.fireDataSheetChange();
                }
            }
        });
    }

    public DataSheetTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DataSheetTableModel tableModel) {
        this.tableModel = tableModel;
        table.setModel(this.tableModel); // Оновлюємо модель у самій таблиці
    }

    public void revalidate() {
        if (table != null) table.revalidate();
        super.revalidate();
    }
}