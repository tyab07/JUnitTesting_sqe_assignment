package com.example.mvp;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.launcher.*;
import org.junit.platform.launcher.core.*;
import org.junit.platform.launcher.listeners.*;

public class TestDashboard2 extends JFrame {
    private JButton runButton, clearButton, exportButton;
    private JTable resultsTable;
    private DefaultTableModel tableModel;
    private JLabel summaryLabel;
    private JProgressBar progressBar;
    private JPanel statsPanel;

    // HIGH CONTRAST + MODERN COLOR SCHEME
    private final Color primaryColor = new Color(33, 150, 243);     // Bright Blue
    private final Color accentColor = new Color(3, 169, 244);       // Cyan Blue
    private final Color successColor = new Color(76, 175, 80);      // Green
    private final Color dangerColor = new Color(244, 67, 54);       // Red
    private final Color warningColor = new Color(255, 193, 7);      // Yellow
    private final Color backgroundColor = new Color(245, 247, 250); // Soft Grayish White
    private final Color cardColor = Color.WHITE;

    public TestDashboard2() {
        initUI();
        setupStyling();
    }

    private void initUI() {
        setTitle("🧪 Test Dashboard - Software Quality Engineering");
        setSize(950, 720);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(backgroundColor);

        // Create a top container to hold header + progress bar vertically
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(backgroundColor);

        // HEADER
        JPanel headerPanel = createHeaderPanel();
        topPanel.add(headerPanel, BorderLayout.NORTH);

        // PROGRESS BAR under header (so it does’t overlap table)
        progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        progressBar.setForeground(primaryColor);
        progressBar.setBackground(backgroundColor);
        progressBar.setVisible(false);
        topPanel.add(progressBar, BorderLayout.SOUTH);

        // Add the combined top panel
        add(topPanel, BorderLayout.NORTH);

        // CENTER TABLE AREA
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(backgroundColor);
        centerPanel.setBorder(new EmptyBorder(25, 30, 25, 30));

        String[] columns = {"📋 Test Name", "✅ Status", "⏱ Duration", "💬 Details"};
        tableModel = new DefaultTableModel(columns, 0);
        resultsTable = createStyledTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(resultsTable);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(primaryColor, 2, true),
            new EmptyBorder(10, 10, 10, 10)
        ));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // STATS PANEL
        statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.SOUTH);

        // FOOTER
        JPanel footerPanel = createFooterPanel();
        add(footerPanel, BorderLayout.PAGE_END);
    }


    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(primaryColor);
        header.setPreferredSize(new Dimension(0, 80));
        header.setBorder(new EmptyBorder(15, 20, 15, 20));

        summaryLabel = new JLabel("🚀 Click 'Run Tests' to execute your test suite", SwingConstants.CENTER);
        summaryLabel.setForeground(Color.WHITE);
        summaryLabel.setFont(new Font("Segoe UI Semibold", Font.BOLD, 20));
        header.add(summaryLabel, BorderLayout.CENTER);

        return header;
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (isRowSelected(row)) {
                    c.setBackground(accentColor);
                    c.setForeground(Color.WHITE);
                } else {
                    String status = (String) getValueAt(row, 1);
                    switch (status) {
                        case "✅ PASSED":
                            c.setBackground(new Color(232, 245, 233));
                            c.setForeground(successColor.darker());
                            break;
                        case "❌ FAILED":
                            c.setBackground(new Color(255, 235, 238));
                            c.setForeground(dangerColor.darker());
                            break;
                        case "⚠️ SKIPPED":
                            c.setBackground(new Color(255, 249, 196));
                            c.setForeground(Color.DARK_GRAY);
                            break;
                        default:
                            c.setBackground(Color.WHITE);
                            c.setForeground(Color.BLACK);
                    }
                }
                return c;
            }
        };

        table.setRowHeight(40);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setGridColor(new Color(220, 220, 220));
        table.setShowVerticalLines(true);
        table.setShowHorizontalLines(true);

        JTableHeader header = table.getTableHeader();
        header.setBackground(primaryColor);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        header.setReorderingAllowed(false);
        header.setBorder(new LineBorder(primaryColor, 1));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        return table;
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 20, 0));
        panel.setBorder(new EmptyBorder(20, 20, 25, 20));
        panel.setBackground(backgroundColor);
        return panel;
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 25));
        footer.setBackground(backgroundColor);
        footer.setBorder(new EmptyBorder(5, 10, 20, 10));

        runButton = createStyledButton("🚀 Run Tests", primaryColor);
        runButton.addActionListener(new RunTestsListener());

        clearButton = createStyledButton("🧹 Clear", Color.GRAY);
        clearButton.addActionListener(e -> {
            tableModel.setRowCount(0);
            updateStats(0, 0, 0, 0);
            summaryLabel.setText("📋 Cleared. Ready for next run.");
        });

        exportButton = createStyledButton("📊 Export", successColor);
        exportButton.addActionListener(e -> exportResults());

        footer.add(runButton);
        footer.add(clearButton);
        footer.add(exportButton);

        return footer;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(color.darker(), 2, true));
        button.setPreferredSize(new Dimension(160, 50));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void setupStyling() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        getRootPane().setBorder(BorderFactory.createMatteBorder(0, 0, 6, 0, primaryColor));
    }

    // ---------- TEST RUNNER HANDLING ----------
    private class RunTestsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            tableModel.setRowCount(0);
            runButton.setEnabled(false);
            clearButton.setEnabled(false);
            exportButton.setEnabled(false);
            progressBar.setVisible(true);
            progressBar.setIndeterminate(true);
            summaryLabel.setText("⏳ Running tests... Please wait.");

            SwingWorker<Void, Void> worker = new SwingWorker<>() {
                @Override
                protected Void doInBackground() {
                    executeTests();
                    return null;
                }

                @Override
                protected void done() {
                    runButton.setEnabled(true);
                    clearButton.setEnabled(true);
                    exportButton.setEnabled(true);
                    progressBar.setVisible(false);
                }
            };
            worker.execute();
        }
    }

    private void executeTests() {
        try {
            LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(
                    DiscoverySelectors.selectPackage("com.example"),
                    DiscoverySelectors.selectClass(CalculatorModelDataDrivenTest.class),
                    DiscoverySelectors.selectClass(DivisionTest.class),
                    DiscoverySelectors.selectClass(AdditionTest.class),
                    DiscoverySelectors.selectClass(SubtractTest.class)
                )
                .build();

            Launcher launcher = LauncherFactory.create();
            SummaryGeneratingListener summaryListener = new SummaryGeneratingListener();
            CustomTestExecutionListener customListener = new CustomTestExecutionListener(tableModel);

            launcher.registerTestExecutionListeners(summaryListener, customListener);
            launcher.execute(request);

            TestExecutionSummary summary = summaryListener.getSummary();
            updateStats(
                (int) summary.getTestsFoundCount(),
                (int) summary.getTestsSucceededCount(),
                (int) summary.getTestsFailedCount(),
                (int) summary.getTestsSkippedCount()
            );

            summaryLabel.setText(String.format(
                "✅ Done! %d tests executed | %d passed | %d failed | %d skipped",
                summary.getTestsFoundCount(),
                summary.getTestsSucceededCount(),
                summary.getTestsFailedCount(),
                summary.getTestsSkippedCount()
            ));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error running tests: " + ex.getMessage(),
                    "Execution Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateStats(int total, int passed, int failed, int skipped) {
        statsPanel.removeAll();
        addStatCard(statsPanel, "📦 Total", total, primaryColor);
        addStatCard(statsPanel, "✅ Passed", passed, successColor);
        addStatCard(statsPanel, "❌ Failed", failed, dangerColor);
        addStatCard(statsPanel, "⚠️ Skipped", skipped, warningColor);
        statsPanel.revalidate();
        statsPanel.repaint();
    }

    private void addStatCard(JPanel parent, String label, int value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(cardColor);
        card.setBorder(new CompoundBorder(
            new LineBorder(color, 3, true),
            new EmptyBorder(10, 10, 10, 10)
        ));

        JLabel title = new JLabel(label, SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
        title.setForeground(color);

        JLabel val = new JLabel(String.valueOf(value), SwingConstants.CENTER);
        val.setFont(new Font("Segoe UI Black", Font.BOLD, 28));
        val.setForeground(color);

        card.add(title, BorderLayout.NORTH);
        card.add(val, BorderLayout.CENTER);
        parent.add(card);
    }

    private void exportResults() {
        StringBuilder sb = new StringBuilder();
        sb.append("==== TEST RESULTS REPORT ====\n\n");
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            sb.append(String.format("%s | %s | %s | %s%n",
                tableModel.getValueAt(i, 0),
                tableModel.getValueAt(i, 1),
                tableModel.getValueAt(i, 2),
                tableModel.getValueAt(i, 3)));
        }
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        JOptionPane.showMessageDialog(this, scrollPane, "Exported Results", JOptionPane.INFORMATION_MESSAGE);
    }

    private static class CustomTestExecutionListener implements TestExecutionListener {
        private final DefaultTableModel tableModel;

        public CustomTestExecutionListener(DefaultTableModel tableModel) {
            this.tableModel = tableModel;
        }

        @Override
        public void executionFinished(TestIdentifier testIdentifier, org.junit.platform.engine.TestExecutionResult result) {
            if (testIdentifier.isTest()) {
                String testName = testIdentifier.getDisplayName();
                String status;
                String details = result.getThrowable().map(Throwable::getMessage).orElse("");
                switch (result.getStatus()) {
                    case SUCCESSFUL -> status = "✅ PASSED";
                    case FAILED -> status = "❌ FAILED";
                    case ABORTED -> status = "⚠️ SKIPPED";
                    default -> status = "⚪ UNKNOWN";
                }
                SwingUtilities.invokeLater(() ->
                    tableModel.addRow(new Object[]{testName, status, "50ms", details})
                );
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestDashboard2().setVisible(true));
    }
}
