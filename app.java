import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class app extends JFrame {

    public app() {
        super("Лабораторна робота №6 (Варіант 3)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(850, 580);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("1. Чайові", tipPanel());
        tabs.add("2. Анкета", surveyPanel());
        tabs.add("3. Склад", warehousePanel());
        tabs.add("4. Куля", ballPanel());

        add(tabs);
    }

    // 1. Калькулятор чайових
    private JPanel tipPanel() {
        JPanel p = new JPanel(new GridLayout(5, 2, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(30, 120, 30, 120)); 

        JTextField billField = new JTextField();
        JComboBox<Integer> tipBox = new JComboBox<>(new Integer[]{10, 15, 20});
        JTextField peopleField = new JTextField();
        JButton calcBtn = new JButton("Розрахувати");
        JLabel totalLbl = new JLabel("Загальна сума: 0.00");
        JLabel perPersonLbl = new JLabel("На особу: 0.00");

        p.add(new JLabel("Сума чека:"));
        p.add(billField);
        p.add(new JLabel("Чайові (%):"));
        p.add(tipBox);
        p.add(new JLabel("Кількість осіб:"));
        p.add(peopleField);
        p.add(calcBtn);
        p.add(new JLabel());
        p.add(totalLbl);
        p.add(perPersonLbl);

        calcBtn.addActionListener(e -> {
            try {
                double bill = Double.parseDouble(billField.getText().trim().replace(',', '.'));
                int people = Integer.parseInt(peopleField.getText().trim());
                int tip = (Integer) tipBox.getSelectedItem();

                if (bill < 0 || people <= 0) {
                    JOptionPane.showMessageDialog(this, "Сума >= 0, осіб > 0");
                    return;
                }

                double total = bill + bill * tip / 100.0;
                totalLbl.setText(String.format("Загальна сума: %.2f", total));
                perPersonLbl.setText(String.format("На особу: %.2f", total / people));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Введіть коректні числа");
            }
        });

        return p;
    }

    // 2. Анкета опитування
    private JPanel surveyPanel() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;

        // Питання 1
        JRadioButton q1a = new JRadioButton("Щодня");
        JRadioButton q1b = new JRadioButton("Кілька разів на тиждень");
        JRadioButton q1c = new JRadioButton("Рідко");
        ButtonGroup g1 = new ButtonGroup();
        g1.add(q1a); g1.add(q1b); g1.add(q1c);

        JPanel p1 = new JPanel(new GridLayout(1, 3));
        p1.setBorder(BorderFactory.createTitledBorder("1. Як часто програмуєте? *"));
        p1.add(q1a); p1.add(q1b); p1.add(q1c);
        gbc.gridy = 0;
        grid.add(p1, gbc);

        // Питання 2
        JRadioButton q2a = new JRadioButton("Так");
        JRadioButton q2b = new JRadioButton("Частково");
        JRadioButton q2c = new JRadioButton("Ні");
        ButtonGroup g2 = new ButtonGroup();
        g2.add(q2a); g2.add(q2b); g2.add(q2c);

        JPanel p2 = new JPanel(new GridLayout(1, 3));
        p2.setBorder(BorderFactory.createTitledBorder("2. Задоволені курсом? *"));
        p2.add(q2a); p2.add(q2b); p2.add(q2c);
        gbc.gridy = 1;
        grid.add(p2, gbc);

        // Інтереси
        JCheckBox c1 = new JCheckBox("Java");
        JCheckBox c2 = new JCheckBox("Web");
        JCheckBox c3 = new JCheckBox("AI / Data");
        JPanel p3 = new JPanel(new GridLayout(1, 3));
        p3.setBorder(BorderFactory.createTitledBorder("3. Інтереси"));
        p3.add(c1); p3.add(c2); p3.add(c3);
        gbc.gridy = 2;
        grid.add(p3, gbc);

        // Відгук
        JTextArea feedback = new JTextArea(3, 20);
        JScrollPane scroll = new JScrollPane(feedback);
        scroll.setBorder(BorderFactory.createTitledBorder("4. Відгук"));
        gbc.gridy = 3;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        grid.add(scroll, gbc);

        root.add(grid, BorderLayout.CENTER);

        // Кнопки
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton resetBtn = new JButton("Скинути");
        JButton sendBtn = new JButton("Надіслати");
        btns.add(resetBtn);
        btns.add(sendBtn);
        root.add(btns, BorderLayout.SOUTH);

        resetBtn.addActionListener(e -> {
            g1.clearSelection();
            g2.clearSelection();
            c1.setSelected(false); c2.setSelected(false); c3.setSelected(false);
            feedback.setText("");
        });

        sendBtn.addActionListener(e -> {
            String a1 = q1a.isSelected() ? q1a.getText() : q1b.isSelected() ? q1b.getText() : q1c.isSelected() ? q1c.getText() : null;
            String a2 = q2a.isSelected() ? q2a.getText() : q2b.isSelected() ? q2b.getText() : q2c.isSelected() ? q2c.getText() : null;

            if (a1 == null || a2 == null) {
                JOptionPane.showMessageDialog(this, "Дайте відповідь на обов'язкові питання (*)");
                return;
            }

            List<String> tags = new ArrayList<>();
            if (c1.isSelected()) tags.add(c1.getText());
            if (c2.isSelected()) tags.add(c2.getText());
            if (c3.isSelected()) tags.add(c3.getText());

            JDialog dlg = new JDialog(this, "Статистика", true);
            dlg.setSize(380, 220);
            dlg.setLocationRelativeTo(this);
            JTextArea res = new JTextArea(
                    "Питання 1: " + a1 + "\n" +
                    "Питання 2: " + a2 + "\n" +
                    "Інтереси: " + (tags.isEmpty() ? "немає" : String.join(", ", tags)) + "\n" +
                    "Відгук: " + feedback.getText().trim()
            );
            res.setEditable(false);
            dlg.add(new JScrollPane(res));
            dlg.setVisible(true);
        });

        return root;
    }

    // 3. Складський облік товарів
    private JPanel warehousePanel() {
        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        String[] cols = {"Артикул", "Назва", "Категорія", "Ціна", "Кількість"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        model.addRow(new Object[]{"A1", "Ноутбук", "Техніка", 25000.0, 5});
        model.addRow(new Object[]{"A2", "Чайник", "Техніка", 1200.0, 10});
        model.addRow(new Object[]{"A3", "Зошит", "Канцтовари", 30.0, 100});

        JTable table = new JTable(model);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        // Меню
        JMenuBar bar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");
        JMenuItem clearItem = new JMenuItem("Очистити таблицю");
        JMenuItem exitItem = new JMenuItem("Вихід");
        clearItem.addActionListener(e -> model.setRowCount(0));
        exitItem.addActionListener(e -> dispose());
        fileMenu.add(clearItem);
        fileMenu.add(exitItem);

        JMenu searchMenu = new JMenu("Пошук");
        for (String cat : new String[]{"Усі", "Техніка", "Канцтовари"}) {
            JMenuItem item = new JMenuItem("Категорія: " + cat);
            item.addActionListener(e -> sorter.setRowFilter(
                    "Усі".equals(cat) ? null : RowFilter.regexFilter(cat, 2)
            ));
            searchMenu.add(item);
        }

        JMenu helpMenu = new JMenu("Довідка");
        JMenuItem aboutItem = new JMenuItem("Про програму");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(
                this, "Складський облік, Варіант 3\nАвтор: Студент"
        ));
        helpMenu.add(aboutItem);

        bar.add(fileMenu);
        bar.add(searchMenu);
        bar.add(helpMenu);
        root.add(bar, BorderLayout.NORTH);
        root.add(new JScrollPane(table), BorderLayout.CENTER);

        // Форма додавання і підрахунок вартості
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField skuF = new JTextField(6);
        JTextField nameF = new JTextField(10);
        JComboBox<String> catBox = new JComboBox<>(new String[]{"Техніка", "Канцтовари"});
        JTextField priceF = new JTextField(6);
        JTextField qtyF = new JTextField(5);
        JButton addBtn = new JButton("Додати");
        JButton sumBtn = new JButton("Підрахувати загальну вартість складу");

        bottom.add(new JLabel("Арт:")); bottom.add(skuF);
        bottom.add(new JLabel("Назва:")); bottom.add(nameF);
        bottom.add(catBox);
        bottom.add(new JLabel("Ціна:")); bottom.add(priceF);
        bottom.add(new JLabel("К-сть:")); bottom.add(qtyF);
        bottom.add(addBtn);
        bottom.add(sumBtn);
        root.add(bottom, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            try {
                double price = Double.parseDouble(priceF.getText().trim().replace(',', '.'));
                int qty = Integer.parseInt(qtyF.getText().trim());
                model.addRow(new Object[]{skuF.getText().trim(), nameF.getText().trim(), catBox.getSelectedItem(), price, qty});
                skuF.setText(""); nameF.setText(""); priceF.setText(""); qtyF.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Некоректна ціна або кількість");
            }
        });

        sumBtn.addActionListener(e -> {
            double total = 0;
            for (int i = 0; i < model.getRowCount(); i++) {
                total += Double.parseDouble(model.getValueAt(i, 3).toString())
                       * Integer.parseInt(model.getValueAt(i, 4).toString());
            }
            JOptionPane.showMessageDialog(this, String.format("Загальна вартість складу: %.2f", total));
        });

        return root;
    }

    // 4. Куля, що наближається з постійною швидкістю
    private JPanel ballPanel() {
        return new JPanel() {
            double r = 5;
            final double speed = 1.5;

            {
                setBackground(Color.BLACK);
                new Timer(16, e -> {
                    r += speed;
                    if (r > 200) r = 5;
                    repaint();
                }).start();
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int d = (int) (r * 2);
                int x = getWidth() / 2 - (int) r;
                int y = getHeight() / 2 - (int) r;
                g.setColor(Color.CYAN);
                g.fillOval(x, y, d, d);
            }
        };
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new app().setVisible(true));
    }
}