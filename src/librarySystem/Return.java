
package librarySystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class Return extends javax.swing.JFrame {

    /**
     * Creates new form Return
     */
    public Return() {
        initComponents();

        memberNamebox.setEditable(false);

        borrowedBooksTable.setSelectionMode(
                javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION
        );
    }

    /**
     * Load all currently borrowed books for a member.
     */
    private void loadBorrowedBooks(String memberId) {

        DefaultTableModel model =
                (DefaultTableModel) borrowedBooksTable.getModel();

        model.setRowCount(0);

        String sql =
                "SELECT br.borrowId, b.bookId, b.title, " +
                "br.borrowDate, br.dueDate " +
                "FROM borrow_records br " +
                "JOIN books b ON br.bookId = b.bookId " +
                "WHERE br.memberId = ? AND br.returnDate IS NULL " +
                "ORDER BY br.borrowId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, Integer.parseInt(memberId));

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    Object[] row = {
                        rs.getInt("borrowId"),
                        rs.getInt("bookId"),
                        rs.getString("title"),
                        rs.getDate("borrowDate"),
                        rs.getDate("dueDate")
                    };

                    model.addRow(row);
                }
            }

        } catch (SQLException | NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading borrowed books: " + e.getMessage()
            );
        }
    }

    /**
     * Initialize the form.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jButton11 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        memberIdbox = new javax.swing.JTextField();
        memberNamebox = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        borrowedBooksTable = new javax.swing.JTable();
        returnBtn = new javax.swing.JButton();
        loadBtn = new javax.swing.JButton();

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel4.setText("Search");

        jButton11.setText("Search");

        jPanel4.setBackground(new java.awt.Color(0, 102, 153));

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 48));
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Issue Books");

        javax.swing.GroupLayout jPanel4Layout =
                new javax.swing.GroupLayout(jPanel4);

        jPanel4.setLayout(jPanel4Layout);

        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(
                javax.swing.GroupLayout.Alignment.TRAILING,
                jPanel4Layout.createSequentialGroup()
                    .addContainerGap(404, Short.MAX_VALUE)
                    .addComponent(
                        jLabel6,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        440,
                        javax.swing.GroupLayout.PREFERRED_SIZE
                    )
                    .addGap(380, 380, 380)
            )
        );

        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel6)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(255, 247, 245));

        jPanel5.setBackground(new java.awt.Color(0, 102, 153));

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 48));
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Return Books");

        javax.swing.GroupLayout jPanel5Layout =
                new javax.swing.GroupLayout(jPanel5);

        jPanel5.setLayout(jPanel5Layout);

        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(
                javax.swing.GroupLayout.Alignment.TRAILING,
                jPanel5Layout.createSequentialGroup()
                    .addContainerGap(382, Short.MAX_VALUE)
                    .addComponent(
                        jLabel7,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        440,
                        javax.swing.GroupLayout.PREFERRED_SIZE
                    )
                    .addGap(380, 380, 380)
            )
        );

        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel7)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));

        jButton2.setBackground(new java.awt.Color(0, 0, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Dashboard");
        jButton2.setBorder(null);
        jButton2.addActionListener(evt -> jButton2ActionPerformed(evt));

        jButton6.setBackground(new java.awt.Color(0, 0, 0));
        jButton6.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Books");
        jButton6.setBorder(null);
        jButton6.addActionListener(evt -> jButton6ActionPerformed(evt));

        jButton3.setBackground(new java.awt.Color(0, 0, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Members");
        jButton3.setBorder(null);
        jButton3.addActionListener(evt -> jButton3ActionPerformed(evt));

        jButton5.setBackground(new java.awt.Color(0, 0, 0));
        jButton5.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Reports");
        jButton5.setBorder(null);
        jButton5.addActionListener(evt -> jButton5ActionPerformed(evt));

        jButton8.setBackground(new java.awt.Color(255, 0, 88));
        jButton8.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Logout");
        jButton8.setBorder(null);
        jButton8.addActionListener(evt -> jButton8ActionPerformed(evt));

        jButton15.setBackground(new java.awt.Color(0, 0, 0));
        jButton15.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton15.setForeground(new java.awt.Color(255, 255, 255));
        jButton15.setText("Return");
        jButton15.setBorder(null);
        jButton15.addActionListener(evt -> jButton15ActionPerformed(evt));

        jButton4.setBackground(new java.awt.Color(0, 0, 0));
        jButton4.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18));
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Borrow");
        jButton4.setBorder(null);
        jButton4.addActionListener(evt -> jButton4ActionPerformed(evt));

        javax.swing.GroupLayout jPanel3Layout =
                new javax.swing.GroupLayout(jPanel3);

        jPanel3.setLayout(jPanel3Layout);

        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.LEADING
                )
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel3Layout.createParallelGroup(
                            javax.swing.GroupLayout.Alignment.LEADING
                        )
                            .addComponent(jButton2, 129, 129, 129)
                            .addComponent(jButton4, 129, 129, 129))
                        .addPreferredGap(
                            javax.swing.LayoutStyle.ComponentPlacement.RELATED
                        )
                        .addGroup(jPanel3Layout.createParallelGroup(
                            javax.swing.GroupLayout.Alignment.LEADING, false
                        )
                            .addComponent(jButton15, 128, 128, 128)
                            .addComponent(jButton6, 128, 128, 128))
                        .addPreferredGap(
                            javax.swing.LayoutStyle.ComponentPlacement.RELATED
                        )
                        .addGroup(jPanel3Layout.createParallelGroup(
                            javax.swing.GroupLayout.Alignment.LEADING, false
                        )
                            .addComponent(jButton3, 139, 139, 139)
                            .addComponent(jButton5, 139, 139, 139)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jButton8, 384, 384, 384)))
                .addContainerGap(33, Short.MAX_VALUE))
        );

        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel3Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.LEADING, false
                )
                    .addComponent(jButton3, 72, 72, Short.MAX_VALUE)
                    .addComponent(jButton6, 72, 72, Short.MAX_VALUE)
                    .addComponent(jButton2, 72, 72, Short.MAX_VALUE))
                .addPreferredGap(
                    javax.swing.LayoutStyle.ComponentPlacement.RELATED
                )
                .addGroup(jPanel3Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(jButton15, 74, 74, 74)
                    .addComponent(jButton5, 74, 74, 74)
                    .addComponent(jButton4, 74, 74, 74))
                .addGap(49, 49, 49)
                .addComponent(jButton8, 45, 45, 45)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel2.setText("Member ID");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel5.setText("Member Name");

        borrowedBooksTable.setModel(
            new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[] {
                    "Borrow ID",
                    "Book ID",
                    "Title",
                    "Borrow Date",
                    "Due Date"
                }
            ) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            }
        );

        jScrollPane1.setViewportView(borrowedBooksTable);

        returnBtn.setBackground(new java.awt.Color(0, 0, 0));
        returnBtn.setFont(new java.awt.Font("Segoe UI", 0, 14));
        returnBtn.setForeground(new java.awt.Color(255, 255, 255));
        returnBtn.setText("Return Book");
        returnBtn.addActionListener(evt -> returnBtnActionPerformed(evt));

        loadBtn.setBackground(new java.awt.Color(0, 0, 0));
        loadBtn.setFont(new java.awt.Font("Segoe UI", 0, 14));
        loadBtn.setForeground(new java.awt.Color(255, 255, 255));
        loadBtn.setText("Load Books");
        loadBtn.addActionListener(evt -> loadBtnActionPerformed(evt));

        javax.swing.GroupLayout jPanel1Layout =
                new javax.swing.GroupLayout(jPanel1);

        jPanel1.setLayout(jPanel1Layout);

        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.LEADING
                )
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                        jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(
                            javax.swing.GroupLayout.Alignment.TRAILING
                        )
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(
                                    javax.swing.GroupLayout.Alignment.LEADING
                                )
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel2, 83, 83, 83))
                                .addGap(49, 49, 49)
                                .addGroup(jPanel1Layout.createParallelGroup(
                                    javax.swing.GroupLayout.Alignment.LEADING, false
                                )
                                    .addComponent(memberIdbox)
                                    .addComponent(memberNamebox, 497, 497, 497)))
                            .addComponent(jScrollPane1, 656, 656, 656))
                        .addGap(15, 15, 15))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                        jPanel1Layout.createSequentialGroup()
                        .addComponent(returnBtn, 193, 193, 193)
                        .addGap(61, 61, 61)
                        .addComponent(loadBtn, 193, 193, 193)
                        .addGap(105, 105, 105))))
        );

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(jLabel2)
                    .addComponent(memberIdbox, 34, 34, 34))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(jLabel5)
                    .addComponent(memberNamebox, 34, 34, 34))
                .addPreferredGap(
                    javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                    39, Short.MAX_VALUE
                )
                .addComponent(jScrollPane1, 201, 201, 201)
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(returnBtn, 59, 59, 59)
                    .addComponent(loadBtn, 59, 59, 59))
                .addGap(29, 29, 29))
        );

        javax.swing.GroupLayout jPanel2Layout =
                new javax.swing.GroupLayout(jPanel2);

        jPanel2.setLayout(jPanel2Layout);

        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                jPanel2Layout.createSequentialGroup()
                .addContainerGap(29, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.LEADING
                )
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                        jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel5,
                            javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel3,
                            javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(jPanel1,
                            javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );

        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel5,
                    javax.swing.GroupLayout.PREFERRED_SIZE,
                    javax.swing.GroupLayout.DEFAULT_SIZE,
                    javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel2Layout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.LEADING
                )
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jPanel3,
                            javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jPanel1,
                            javax.swing.GroupLayout.PREFERRED_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout =
                new javax.swing.GroupLayout(getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addComponent(jPanel2,
                javax.swing.GroupLayout.DEFAULT_SIZE,
                javax.swing.GroupLayout.DEFAULT_SIZE,
                Short.MAX_VALUE)
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addComponent(jPanel2,
                javax.swing.GroupLayout.DEFAULT_SIZE,
                javax.swing.GroupLayout.DEFAULT_SIZE,
                Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>

    // Dashboard
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        new Home().setVisible(true);
        this.dispose();
    }

    // Books
    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {
        new Books().setVisible(true);
        this.dispose();
    }

    // Members
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        new Members().setVisible(true);
        this.dispose();
    }

    // Reports
    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
        new Reports().setVisible(true);
        this.dispose();
    }

    // Logout
    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            new Login().setVisible(true);
            this.dispose();
        }
    }

    // Return page
    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {
        new Return().setVisible(true);
        this.dispose();
    }

    // Borrow page
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
        new Borrow().setVisible(true);
        this.dispose();
    }

    /**
     * Return selected books.
     */
    private void returnBtnActionPerformed(java.awt.event.ActionEvent evt) {

        String memberId = memberIdbox.getText().trim();

        if (memberId.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Member ID first."
            );
            return;
        }

        int[] selectedRows = borrowedBooksTable.getSelectedRows();

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select at least one book to return."
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to return the selected book(s)?",
                "Confirm Return",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String updateBorrowSql =
                "UPDATE borrow_records SET returnDate = ? " +
                "WHERE borrowId = ? AND memberId = ? AND returnDate IS NULL";

        String updateBookSql =
                "UPDATE books SET quantity = quantity + 1 WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement pstBorrow =
                         con.prepareStatement(updateBorrowSql);
                 PreparedStatement pstBook =
                         con.prepareStatement(updateBookSql)) {

                java.sql.Date today =
                        java.sql.Date.valueOf(LocalDate.now());

                for (int row : selectedRows) {

                    int borrowId = Integer.parseInt(
                            borrowedBooksTable.getValueAt(row, 0).toString()
                    );

                    int bookId = Integer.parseInt(
                            borrowedBooksTable.getValueAt(row, 1).toString()
                    );

                    pstBorrow.setDate(1, today);
                    pstBorrow.setInt(2, borrowId);
                    pstBorrow.setInt(3, Integer.parseInt(memberId));

                    int borrowUpdated = pstBorrow.executeUpdate();

                    if (borrowUpdated != 1) {
                        throw new SQLException(
                                "A selected borrow record could not be updated. " +
                                "Please reload the borrowed books."
                        );
                    }

                    pstBook.setInt(1, bookId);

                    int bookUpdated = pstBook.executeUpdate();

                    if (bookUpdated != 1) {
                        throw new SQLException(
                                "Could not update the quantity for Book ID: " +
                                bookId
                        );
                    }
                }

                con.commit();

                JOptionPane.showMessageDialog(
                        this,
                        "Book(s) returned successfully!"
                );

            } catch (SQLException | NumberFormatException e) {

                con.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "Return failed. No changes were saved.\n" +
                        e.getMessage()
                );

                return;

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + e.getMessage()
            );

            return;
        }

        loadBorrowedBooks(memberId);
        borrowedBooksTable.clearSelection();
    }

    /**
     * Load member details and their borrowed books.
     */
    private void loadBtnActionPerformed(java.awt.event.ActionEvent evt) {

        String memberId = memberIdbox.getText().trim();

        if (memberId.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Member ID first."
            );
            return;
        }

        try {
            Integer.parseInt(memberId);
        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid Member ID."
            );

            return;
        }

        String sql =
                "SELECT fname, lname FROM member_register WHERE memberId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, Integer.parseInt(memberId));

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    String fullName =
                            rs.getString("fname") + " " +
                            rs.getString("lname");

                    memberNamebox.setText(fullName);

                    loadBorrowedBooks(memberId);

                    if (borrowedBooksTable.getRowCount() == 0) {

                        JOptionPane.showMessageDialog(
                                this,
                                "This member has no currently borrowed books."
                        );
                    }

                } else {

                    memberNamebox.setText("");

                    DefaultTableModel model =
                            (DefaultTableModel) borrowedBooksTable.getModel();

                    model.setRowCount(0);

                    JOptionPane.showMessageDialog(
                            this,
                            "No member found with ID: " + memberId
                    );
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading member details: " + e.getMessage()
            );
        }
    }

    /**
     * Main method
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new Return().setVisible(true);
        });
    }

    // Variables declaration
    private javax.swing.JTable borrowedBooksTable;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JButton loadBtn;
    private javax.swing.JTextField memberIdbox;
    private javax.swing.JTextField memberNamebox;
    private javax.swing.JButton returnBtn;
    // End of variables declaration
}
