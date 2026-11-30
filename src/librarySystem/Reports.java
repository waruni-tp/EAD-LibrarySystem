
package librarySystem;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JRResultSetDataSource;
import net.sf.jasperreports.view.JasperViewer;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Reports extends javax.swing.JFrame {

    public Reports() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jButton30 = new javax.swing.JButton();
        jButton31 = new javax.swing.JButton();
        jButton32 = new javax.swing.JButton();
        jButton33 = new javax.swing.JButton();
        jButton34 = new javax.swing.JButton();
        jButton35 = new javax.swing.JButton();
        jButton36 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        getReport = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        getReport1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        getReport2 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 247, 245));

        jPanel4.setBackground(new java.awt.Color(51, 51, 51));

        jButton30.setBackground(new java.awt.Color(0, 0, 0));
        jButton30.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton30.setForeground(new java.awt.Color(255, 255, 255));
        jButton30.setText("Dashboard");
        jButton30.setBorder(null);
        jButton30.addActionListener(evt -> jButton30ActionPerformed(evt));

        jButton31.setBackground(new java.awt.Color(0, 0, 0));
        jButton31.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton31.setForeground(new java.awt.Color(255, 255, 255));
        jButton31.setText("Books");
        jButton31.setBorder(null);
        jButton31.addActionListener(evt -> jButton31ActionPerformed(evt));

        jButton32.setBackground(new java.awt.Color(0, 0, 0));
        jButton32.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton32.setForeground(new java.awt.Color(255, 255, 255));
        jButton32.setText("Members");
        jButton32.setBorder(null);
        jButton32.addActionListener(evt -> jButton32ActionPerformed(evt));

        jButton33.setBackground(new java.awt.Color(0, 0, 0));
        jButton33.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton33.setForeground(new java.awt.Color(255, 255, 255));
        jButton33.setText("Borrow");
        jButton33.setBorder(null);
        jButton33.addActionListener(evt -> jButton33ActionPerformed(evt));

        jButton34.setBackground(new java.awt.Color(255, 0, 88));
        jButton34.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton34.setForeground(new java.awt.Color(255, 255, 255));
        jButton34.setText("Logout");
        jButton34.setBorder(null);
        jButton34.addActionListener(evt -> jButton34ActionPerformed(evt));

        jButton35.setBackground(new java.awt.Color(0, 0, 0));
        jButton35.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton35.setForeground(new java.awt.Color(255, 255, 255));
        jButton35.setText("Return");
        jButton35.setBorder(null);
        jButton35.addActionListener(evt -> jButton35ActionPerformed(evt));

        jButton36.setBackground(new java.awt.Color(0, 0, 0));
        jButton36.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton36.setForeground(new java.awt.Color(255, 255, 255));
        jButton36.setText("Reports");
        jButton36.setBorder(null);
        jButton36.addActionListener(evt -> jButton36ActionPerformed(evt));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);

        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jButton30, 129, 129, 129)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton31, 128, 128, 128)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton32, 139, 139, 139))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jButton33, 128, 128, 128)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton35, 129, 129, 129)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jButton34, 378, 378, 378)))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton32, javax.swing.GroupLayout.DEFAULT_SIZE, 72, Short.MAX_VALUE)
                    .addComponent(jButton31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton30, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton33, 74, 74, 74)
                    .addComponent(jButton35, 74, 74, 74)
                    .addComponent(jButton36, 74, 74, 74))
                .addGap(18, 18, 18)
                .addComponent(jButton34, 47, 47, 47)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 18));
        jLabel1.setText("Member Borrow Report");

        getReport.setBackground(new java.awt.Color(255, 204, 0));
        getReport.setFont(new java.awt.Font("Segoe UI", 1, 18));
        getReport.setText("Get Report >>");
        getReport.addActionListener(evt -> getReportActionPerformed(evt));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 18));
        jLabel2.setText("Member Return Report");

        getReport1.setBackground(new java.awt.Color(255, 204, 0));
        getReport1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        getReport1.setText("Get Report >>");
        getReport1.addActionListener(evt -> getReport1ActionPerformed(evt));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 18));
        jLabel3.setText("Member Overdue Report");

        getReport2.setBackground(new java.awt.Color(255, 204, 0));
        getReport2.setFont(new java.awt.Font("Segoe UI", 1, 18));
        getReport2.setText("Get Report >>");
        getReport2.addActionListener(evt -> getReport2ActionPerformed(evt));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);

        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, 237, 237, 237)
                    .addComponent(jLabel1, 252, 252, 252)
                    .addComponent(jLabel3, 252, 252, 252))
                .addGap(39, 39, 39)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(getReport2, 191, 191, 191)
                    .addComponent(getReport1, 191, 191, 191)
                    .addComponent(getReport, 191, 191, 191))
                .addContainerGap(67, Short.MAX_VALUE))
        );

        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(getReport, 49, 49, 49))
                .addGap(38, 38, 38)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(getReport1, 48, 48, 48)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(getReport2, 48, 48, 48))
                .addGap(44, 44, 44))
        );

        jPanel2.setBackground(new java.awt.Color(0, 102, 153));

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 48));
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Reports");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);

        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(450, 450, 450)
                .addComponent(jLabel4, 217, 217, 217)
                .addContainerGap(480, Short.MAX_VALUE))
        );

        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel4)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);

        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(59, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }
    // </editor-fold>

    // ---------------------------------------------------------
    // REPORT GENERATION
    // ---------------------------------------------------------

    private void generateReport(String reportTitle, String sql,
                                String[] reportFiles) {

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery();
             InputStream reportStream = loadReportFile(reportFiles)) {

            JRResultSetDataSource dataSource =
                    new JRResultSetDataSource(rs);

            JasperReport jasperReport =
                    JasperCompileManager.compileReport(reportStream);

            Map<String, Object> parameters = new HashMap<>();
            parameters.put("REPORT_TITLE", reportTitle);

            JasperPrint jasperPrint =
                    JasperFillManager.fillReport(
                            jasperReport,
                            parameters,
                            dataSource
                    );

            if (jasperPrint.getPages().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No records found for this report.",
                        "No Data",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            JasperViewer viewer = new JasperViewer(jasperPrint, false);
            viewer.setTitle(reportTitle);
            viewer.setVisible(true);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (JRException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not generate the report: " + ex.getMessage(),
                    "Report Error",
                    JOptionPane.ERROR_MESSAGE
            );
            ex.printStackTrace();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not load the report file: " + ex.getMessage(),
                    "Report Error",
                    JOptionPane.ERROR_MESSAGE
            );
            ex.printStackTrace();
        }
    }

    // Load JRXML files from the classpath or project folders.
    private InputStream loadReportFile(String[] fileNames)
            throws Exception {

        for (String fileName : fileNames) {

            InputStream stream =
                    getClass().getResourceAsStream("/reports/" + fileName);

            if (stream != null) {
                return stream;
            }

            stream = getClass().getResourceAsStream("/resources/reports/" + fileName);

            if (stream != null) {
                return stream;
            }

            String[] paths = {
                "src/resources/reports/" + fileName,
                "resources/reports/" + fileName,
                "reports/" + fileName
            };

            for (String path : paths) {
                try {
                    return new FileInputStream(path);
                } catch (FileNotFoundException ex) {
                    // Try the next possible location.
                }
            }
        }

        throw new FileNotFoundException(
                "No matching JRXML report file was found. "
                + "Please check the reports resource folder."
        );
    }

    // ---------------------------------------------------------
    // REPORT BUTTONS
    // ---------------------------------------------------------

    // Member Return Report
    private void getReportActionPerformed(java.awt.event.ActionEvent evt) {

        String sql =
                "SELECT br.borrowId, br.bookId, br.memberId, " +
                "br.borrowDate, br.dueDate, br.returnDate, " +
                "COALESCE(b.title, 'Unknown Book') AS bookTitle, " +
                "COALESCE(b.author, 'Unknown Author') AS bookAuthor, " +
                "COALESCE(mr.fname, 'Unknown') AS memberFirstName, " +
                "COALESCE(mr.lname, 'Member') AS memberLastName, " +
                "COALESCE(mr.memberType, 'Regular') AS memberType " +
                "FROM borrow_records br " +
                "LEFT JOIN books b ON br.bookId = b.bookId " +
                "LEFT JOIN member_register mr ON br.memberId = mr.memberId " +
                "WHERE br.returnDate IS NOT NULL " +
                "ORDER BY br.borrowId ASC";

        generateReport(
                "Library Return Report",
                sql,
                new String[]{
                    "SimpleReport.jrxml",
                    "MemberReport_Compatible.jrxml",
                    "MemberReport.jrxml"
                }
        );
    }

    // Member Borrow Report
    private void getReport1ActionPerformed(java.awt.event.ActionEvent evt) {

        String sql =
                "SELECT br.borrowId, br.bookId, br.memberId, " +
                "br.borrowDate, br.dueDate, br.returnDate, " +
                "COALESCE(b.title, 'Unknown Book') AS bookTitle, " +
                "COALESCE(b.author, 'Unknown Author') AS bookAuthor, " +
                "COALESCE(mr.fname, 'Unknown') AS memberFirstName, " +
                "COALESCE(mr.lname, 'Member') AS memberLastName, " +
                "COALESCE(mr.memberType, 'Regular') AS memberType " +
                "FROM borrow_records br " +
                "LEFT JOIN books b ON br.bookId = b.bookId " +
                "LEFT JOIN member_register mr ON br.memberId = mr.memberId " +
                "WHERE br.returnDate IS NULL " +
                "ORDER BY br.borrowId ASC";

        generateReport(
                "Library Borrow Report",
                sql,
                new String[]{
                    "BorrowedReport.jrxml",
                    "SimpleReport.jrxml",
                    "MemberReport_Compatible.jrxml",
                    "MemberReport.jrxml"
                }
        );
    }

    // Member Overdue Report
    private void getReport2ActionPerformed(java.awt.event.ActionEvent evt) {

        String sql =
                "SELECT br.borrowId, br.bookId, br.memberId, " +
                "br.borrowDate, br.dueDate, br.returnDate, " +
                "COALESCE(b.title, 'Unknown Book') AS bookTitle, " +
                "COALESCE(b.author, 'Unknown Author') AS bookAuthor, " +
                "COALESCE(mr.fname, 'Unknown') AS memberFirstName, " +
                "COALESCE(mr.lname, 'Member') AS memberLastName, " +
                "COALESCE(mr.memberType, 'Regular') AS memberType, " +
                "DATEDIFF(CURDATE(), br.dueDate) AS daysOverdue " +
                "FROM borrow_records br " +
                "LEFT JOIN books b ON br.bookId = b.bookId " +
                "LEFT JOIN member_register mr ON br.memberId = mr.memberId " +
                "WHERE br.returnDate IS NULL " +
                "AND br.dueDate < CURDATE() " +
                "ORDER BY br.dueDate ASC";

        generateReport(
                "Library Overdue Books Report",
                sql,
                new String[]{
                    "OverdueReport.jrxml",
                    "SimpleReport.jrxml",
                    "MemberReport_Compatible.jrxml",
                    "MemberReport.jrxml"
                }
        );
    }

    // ---------------------------------------------------------
    // NAVIGATION
    // ---------------------------------------------------------

    private void jButton30ActionPerformed(java.awt.event.ActionEvent evt) {
        new Home().setVisible(true);
        this.dispose();
    }

    private void jButton31ActionPerformed(java.awt.event.ActionEvent evt) {
        new Books().setVisible(true);
        this.dispose();
    }

    private void jButton32ActionPerformed(java.awt.event.ActionEvent evt) {
        new Members().setVisible(true);
        this.dispose();
    }

    private void jButton33ActionPerformed(java.awt.event.ActionEvent evt) {
        new Borrow().setVisible(true);
        this.dispose();
    }

    private void jButton34ActionPerformed(java.awt.event.ActionEvent evt) {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(
                    this,
                    "You have been logged out!",
                    "Logout",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new Login().setVisible(true);
            this.dispose();
        }
    }

    private void jButton35ActionPerformed(java.awt.event.ActionEvent evt) {
        new Return().setVisible(true);
        this.dispose();
    }

    private void jButton36ActionPerformed(java.awt.event.ActionEvent evt) {
        new Reports().setVisible(true);
        this.dispose();
    }

    // ---------------------------------------------------------
    // VARIABLES
    // ---------------------------------------------------------

    // Variables declaration - do not modify
    private javax.swing.JButton getReport;
    private javax.swing.JButton getReport1;
    private javax.swing.JButton getReport2;
    private javax.swing.JButton jButton30;
    private javax.swing.JButton jButton31;
    private javax.swing.JButton jButton32;
    private javax.swing.JButton jButton33;
    private javax.swing.JButton jButton34;
    private javax.swing.JButton jButton35;
    private javax.swing.JButton jButton36;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    // End of variables declaration
}
