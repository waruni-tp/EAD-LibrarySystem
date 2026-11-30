
package librarySystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Members extends javax.swing.JFrame {

    public Members() {
        initComponents();
        setLocationRelativeTo(null);
        loadMemberData();
    }

    // Load all members
    private void loadMemberData() {
        loadMemberData("");
    }

    // Load members based on search value
    private void loadMemberData(String searchValue) {

        String query;

        if (searchValue == null || searchValue.trim().isEmpty()) {
            query = "SELECT * FROM member_register ORDER BY memberId";
        } else {
            query = "SELECT * FROM member_register "
                    + "WHERE CAST(memberId AS CHAR) LIKE ? "
                    + "OR fname LIKE ? "
                    + "OR lname LIKE ? "
                    + "OR email LIKE ? "
                    + "OR phoneNo LIKE ? "
                    + "OR memberType LIKE ? "
                    + "ORDER BY memberId";
        }

        DefaultTableModel model =
                (DefaultTableModel) memberTable.getModel();

        model.setRowCount(0);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            if (searchValue != null && !searchValue.trim().isEmpty()) {

                String searchPattern = "%" + searchValue.trim() + "%";

                for (int i = 1; i <= 6; i++) {
                    pst.setString(i, searchPattern);
                }
            }

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    Object[] row = {
                        rs.getString("memberId"),
                        rs.getString("fname"),
                        rs.getString("lname"),
                        rs.getString("email"),
                        rs.getString("phoneNo"),
                        rs.getString("memberType"),
                        rs.getString("regDate"),
                        rs.getString("address")
                    };

                    model.addRow(row);
                }
            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading member data: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        searchbox = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        memberTable = new javax.swing.JTable();
        searchBox = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 247, 245));

        memberTable.setFont(new java.awt.Font("Segoe UI", 1, 12));
        memberTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][]{},
            new String[]{
                "Member ID", "First Name", "Last Name", "Email",
                "Phone Number", "Member Type", "Registration Date", "Address"
            }
        ));
        jScrollPane1.setViewportView(memberTable);

        searchBox.setBackground(new java.awt.Color(0, 102, 153));
        searchBox.setText("Search");
        searchBox.addActionListener(evt -> searchBoxActionPerformed(evt));

        jButton9.setBackground(new java.awt.Color(0, 0, 0));
        jButton9.setFont(new java.awt.Font("Segoe UI", 0, 18));
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("Edit Member");
        jButton9.addActionListener(evt -> jButton9ActionPerformed(evt));

        jButton10.setBackground(new java.awt.Color(0, 0, 0));
        jButton10.setFont(new java.awt.Font("Segoe UI", 0, 18));
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setText("Delete Member");
        jButton10.addActionListener(evt -> jButton10ActionPerformed(evt));

        jButton13.setBackground(new java.awt.Color(0, 0, 0));
        jButton13.setFont(new java.awt.Font("Segoe UI", 0, 18));
        jButton13.setForeground(new java.awt.Color(255, 255, 255));
        jButton13.setText("Add Member");
        jButton13.addActionListener(evt -> jButton13ActionPerformed(evt));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel2.setText("Search");

        jPanel2.setBackground(new java.awt.Color(0, 102, 153));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 48));
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Manage Members");

        javax.swing.GroupLayout jPanel2Layout =
                new javax.swing.GroupLayout(jPanel2);

        jPanel2.setLayout(jPanel2Layout);

        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(384, 384, 384)
                    .addComponent(jLabel3, 440, 440, 440)
                    .addContainerGap(400, Short.MAX_VALUE))
        );

        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(41, 41, 41)
                    .addComponent(jLabel3)
                    .addContainerGap(47, Short.MAX_VALUE))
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
                javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGroup(jPanel3Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addGap(31, 31, 31)
                            .addGroup(jPanel3Layout.createParallelGroup(
                                javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jButton2, 129, 129, 129)
                                .addComponent(jButton4, 129, 129, 129))
                            .addPreferredGap(
                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel3Layout.createParallelGroup(
                                javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jButton15, 128, 128, 128)
                                .addComponent(jButton6, 128, 128, 128))
                            .addPreferredGap(
                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel3Layout.createParallelGroup(
                                javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jButton3, 139, 139, 139)
                                .addComponent(jButton5, 139, 139, 139)))
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addGap(40, 40, 40)
                            .addComponent(jButton8, 384, 384, 384)))
                    .addContainerGap(33, Short.MAX_VALUE))
        );

        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(37, 37, 37)
                    .addGroup(jPanel3Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jButton3,
                            javax.swing.GroupLayout.DEFAULT_SIZE, 72, Short.MAX_VALUE)
                        .addComponent(jButton6,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2,
                            javax.swing.GroupLayout.Alignment.TRAILING,
                            javax.swing.GroupLayout.DEFAULT_SIZE,
                            javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addPreferredGap(
                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanel3Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton15, 74, 74, 74)
                        .addComponent(jButton5, 74, 74, 74)
                        .addComponent(jButton4, 74, 74, 74))
                    .addGap(28, 28, 28)
                    .addComponent(jButton8, 45, 45, 45)
                    .addContainerGap(54, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout =
                new javax.swing.GroupLayout(jPanel1);

        jPanel1.setLayout(jPanel1Layout);

        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                    jPanel1Layout.createSequentialGroup()
                    .addContainerGap(47, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jPanel3,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(
                                javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addPreferredGap(
                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel2)
                                    .addGap(18, 18, 18)
                                    .addComponent(searchbox, 347, 347, 347)
                                    .addGap(33, 33, 33)
                                    .addComponent(searchBox, 132, 132, 132)
                                    .addContainerGap(
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addPreferredGap(
                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jScrollPane1, 716, 716, 716)
                                    .addGap(26, 26, 26))))
                        .addGroup(jPanel1Layout.createParallelGroup(
                            javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                jPanel1Layout.createSequentialGroup()
                                .addComponent(jPanel2,
                                    javax.swing.GroupLayout.PREFERRED_SIZE,
                                    javax.swing.GroupLayout.DEFAULT_SIZE,
                                    javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                jPanel1Layout.createSequentialGroup()
                                .addComponent(jButton13, 155, 155, 155)
                                .addGap(38, 38, 38)
                                .addComponent(jButton9, 155, 155, 155)
                                .addGap(37, 37, 37)
                                .addComponent(jButton10)
                                .addGap(96, 96, 96)))))
        );

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addComponent(jPanel2,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(49, 49, 49)
                            .addGroup(jPanel1Layout.createParallelGroup(
                                javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(searchbox, 34, 34, 34)
                                .addComponent(jLabel2, 47, 47, 47)
                                .addComponent(searchBox, 38, 38, 38))
                            .addGap(35, 35, 35)
                            .addComponent(jScrollPane1, 231, 231, 231))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(71, 71, 71)
                            .addComponent(jPanel3,
                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGap(19, 19, 19)
                    .addGroup(jPanel1Layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton9, 68, 68, 68)
                        .addComponent(jButton10, 68, 68, 68)
                        .addComponent(jButton13, 68, 68, 68))
                    .addContainerGap(32, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout =
                new javax.swing.GroupLayout(getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1,
                    javax.swing.GroupLayout.DEFAULT_SIZE,
                    javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }
    // </editor-fold>

    // Edit selected member
    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {

        int selectedRow = memberTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a member to edit."
            );
            return;
        }

        String memberId = memberTable.getValueAt(selectedRow, 0).toString();
        String fname = memberTable.getValueAt(selectedRow, 1).toString();
        String lname = memberTable.getValueAt(selectedRow, 2).toString();
        String email = memberTable.getValueAt(selectedRow, 3).toString();
        String phoneNo = memberTable.getValueAt(selectedRow, 4).toString();
        String memberType = memberTable.getValueAt(selectedRow, 5).toString();
        String regDate = memberTable.getValueAt(selectedRow, 6).toString();
        String address = memberTable.getValueAt(selectedRow, 7).toString();

        EditMember editPage = new EditMember(
                memberId,
                fname,
                lname,
                email,
                phoneNo,
                memberType,
                regDate,
                address
        );

        editPage.setLocationRelativeTo(null);
        editPage.setVisible(true);
        dispose();
    }

    // Delete selected member
    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {

        int selectedRow = memberTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a member record to delete."
            );
            return;
        }

        int memberId;

        try {
            memberId = Integer.parseInt(
                    memberTable.getValueAt(selectedRow, 0).toString()
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid member ID.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                int borrowCount = 0;

                String checkQuery =
                        "SELECT COUNT(*) FROM borrow_records WHERE memberId = ?";

                try (PreparedStatement checkPst =
                             conn.prepareStatement(checkQuery)) {

                    checkPst.setInt(1, memberId);

                    try (ResultSet rs = checkPst.executeQuery()) {
                        if (rs.next()) {
                            borrowCount = rs.getInt(1);
                        }
                    }
                }

                String warningMessage;

                if (borrowCount > 0) {
                    warningMessage =
                            "WARNING: This member has " + borrowCount
                            + " borrowing record(s).\n\n"
                            + "If you continue:\n"
                            + "- All associated borrowing records will be deleted.\n"
                            + "- The member account will be deleted.\n\n"
                            + "This action cannot be undone.\n\n"
                            + "Do you want to continue?";
                } else {
                    warningMessage =
                            "Are you sure you want to delete this member?\n\n"
                            + "This action cannot be undone.";
                }

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        warningMessage,
                        "Confirm Member Deletion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

                if (confirm != JOptionPane.YES_OPTION) {
                    conn.rollback();
                    return;
                }

                // Delete associated borrowing records first
                if (borrowCount > 0) {

                    String deleteBorrowQuery =
                            "DELETE FROM borrow_records WHERE memberId = ?";

                    try (PreparedStatement deleteBorrowPst =
                                 conn.prepareStatement(deleteBorrowQuery)) {

                        deleteBorrowPst.setInt(1, memberId);
                        deleteBorrowPst.executeUpdate();
                    }
                }

                // Delete member
                String deleteMemberQuery =
                        "DELETE FROM member_register WHERE memberId = ?";

                int rowsAffected;

                try (PreparedStatement deleteMemberPst =
                             conn.prepareStatement(deleteMemberQuery)) {

                    deleteMemberPst.setInt(1, memberId);
                    rowsAffected = deleteMemberPst.executeUpdate();
                }

                if (rowsAffected > 0) {

                    conn.commit();

                    DefaultTableModel model =
                            (DefaultTableModel) memberTable.getModel();

                    model.removeRow(selectedRow);

                    JOptionPane.showMessageDialog(
                            this,
                            "Member deleted successfully.",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                } else {

                    conn.rollback();

                    JOptionPane.showMessageDialog(
                            this,
                            "Member not found. No changes were made.",
                            "Deletion Failed",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (SQLException ex) {

                conn.rollback();
                throw ex;
            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Error deleting member: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Add member
    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {

        Register register = new Register();
        register.setLocationRelativeTo(null);
        register.setVisible(true);
        dispose();
    }

    // Search members
    private void searchBoxActionPerformed(java.awt.event.ActionEvent evt) {

        String searchValue = searchbox.getText().trim();

        loadMemberData(searchValue);

        if (memberTable.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "No matching members found.",
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // Dashboard navigation
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {

        Home home = new Home();
        home.setLocationRelativeTo(null);
        home.setVisible(true);
        dispose();
    }

    // Books navigation
    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {

        Books books = new Books();
        books.setLocationRelativeTo(null);
        books.setVisible(true);
        dispose();
    }

    // Members navigation
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {

        Members members = new Members();
        members.setLocationRelativeTo(null);
        members.setVisible(true);
        dispose();
    }

    // Reports navigation
    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {

        Reports reports = new Reports();
        reports.setLocationRelativeTo(null);
        reports.setVisible(true);
        dispose();
    }

    // Borrow navigation
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {

        Borrow borrow = new Borrow();
        borrow.setLocationRelativeTo(null);
        borrow.setVisible(true);
        dispose();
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

            JOptionPane.showMessageDialog(
                    this,
                    "You have been logged out!",
                    "Logout",
                    JOptionPane.INFORMATION_MESSAGE
            );

            Login login = new Login();
            login.setLocationRelativeTo(null);
            login.setVisible(true);
            dispose();
        }
    }

    // Return navigation
    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {

        Return returnPage = new Return();
        returnPage.setLocationRelativeTo(null);
        returnPage.setVisible(true);
        dispose();
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new Members().setVisible(true);
        });
    }

    // Variables declaration
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable memberTable;
    private javax.swing.JButton searchBox;
    private javax.swing.JTextField searchbox;
    // End of variables declaration
}
