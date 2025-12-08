package view;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.awt.event.KeyEvent;
import Controller.CIssue_Product;

public class VIssue_Product extends javax.swing.JFrame {
    private CIssue_Product controller;
    private double unitPrice = 0.0;
    
     private void clearFields() {
        txtCID.setText("");
        txtCN.setText("");
        txtPID.setText("");
        txtPN.setText("");
        DSissuedate.setDate(null);
        cmbvolume.setSelectedIndex(0);
        txtTOTprice.setText("");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public VIssue_Product() {
        initComponents();
        setSize(947,654);
        controller = new CIssue_Product();
        for (int i = 1; i <= 1000; i++) cmbvolume.addItem(String.valueOf(i));
        loadTable();
    }

    private void loadTable() {
        try {
            ResultSet rs = controller.loadData();
            ResultSetMetaData meta = rs.getMetaData();
            DefaultTableModel model = (DefaultTableModel) tblIssueProduct.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                Vector<String> row = new Vector<>();
                for (int i = 1; i <= meta.getColumnCount(); i++) {
                    row.add(rs.getString(i));
                }
                model.addRow(row);
            }
        } catch (SQLException ex) {
            showError("Error loading issued products: " + ex.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblIssueProduct = new javax.swing.JTable();
        btnadd = new javax.swing.JButton();
        btncancel = new javax.swing.JButton();
        DSissuedate = new com.toedter.calendar.JDateChooser();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtPID = new javax.swing.JTextField();
        txtCID = new javax.swing.JTextField();
        txtTOTprice = new javax.swing.JTextField();
        txtCN = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbvolume = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtPN = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 51, 51));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("                               ISSUE PRODUCT");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 950, 70));

        tblIssueProduct.setBackground(new java.awt.Color(0, 0, 0));
        tblIssueProduct.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        tblIssueProduct.setForeground(new java.awt.Color(255, 255, 255));
        tblIssueProduct.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Customer Name", "Product Name", "Issue Date", "Volume", "TOT price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblIssueProduct.setSelectionBackground(new java.awt.Color(153, 153, 153));
        tblIssueProduct.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblIssueProduct.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblIssueProductMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblIssueProduct);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 460, 810, 160));

        btnadd.setBackground(new java.awt.Color(0, 102, 51));
        btnadd.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnadd.setForeground(new java.awt.Color(255, 255, 255));
        btnadd.setText("ISSUE");
        btnadd.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });
        jPanel1.add(btnadd, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 140, 260, 50));

        btncancel.setBackground(new java.awt.Color(51, 51, 51));
        btncancel.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btncancel.setForeground(new java.awt.Color(255, 255, 255));
        btncancel.setText("Close");
        btncancel.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btncancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancelActionPerformed(evt);
            }
        });
        jPanel1.add(btncancel, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 230, 260, 50));

        DSissuedate.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        jPanel1.add(DSissuedate, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 330, 200, 30));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Issue Date");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 300, -1, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Total price");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 320, 100, 20));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Enter Product ID");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 200, -1, -1));

        txtPID.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPID.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        txtPID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPIDActionPerformed(evt);
            }
        });
        txtPID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPIDKeyPressed(evt);
            }
        });
        jPanel1.add(txtPID, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, 200, 30));

        txtCID.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCID.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        txtCID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCIDKeyPressed(evt);
            }
        });
        jPanel1.add(txtCID, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, 200, 30));

        txtTOTprice.setBackground(new java.awt.Color(204, 204, 204));
        txtTOTprice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTOTprice.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        txtTOTprice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtTOTpriceKeyPressed(evt);
            }
        });
        jPanel1.add(txtTOTprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 350, 200, 30));

        txtCN.setBackground(new java.awt.Color(204, 204, 204));
        txtCN.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCN.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        txtCN.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCNKeyPressed(evt);
            }
        });
        jPanel1.add(txtCN, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 140, 200, 30));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Enter Customer ID");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 110, -1, -1));

        cmbvolume.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbvolumeActionPerformed(evt);
            }
        });
        jPanel1.add(cmbvolume, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 410, 200, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Volume");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 380, -1, -1));

        txtPN.setBackground(new java.awt.Color(204, 204, 204));
        txtPN.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPN.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        txtPN.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPNKeyPressed(evt);
            }
        });
        jPanel1.add(txtPN, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 230, 200, 30));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Background/9nz6z22d.png"))); // NOI18N
        jLabel5.setText("BGRlabel");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 660));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 947, 654));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
            
    try {
            String cid = txtCID.getText().trim();
            String pid = txtPID.getText().trim();
            String date = new SimpleDateFormat("yyyy-MM-dd").format(DSissuedate.getDate());
            int volume = Integer.parseInt(cmbvolume.getSelectedItem().toString());
            double totalPrice = Double.parseDouble(txtTOTprice.getText().trim());

            boolean success = controller.issue(cid, pid, date, volume, totalPrice);
            if (success) {
                JOptionPane.showMessageDialog(this, "Issued Successfully");
                clearFields();
                loadTable();
            } else {
                showError("Issuing failed: Not enough stock or product/customer not found");
            }
        } catch (Exception e) {
            showError("Invalid input: " + e.getMessage());
        }
    }//GEN-LAST:event_btnaddActionPerformed

    private void tblIssueProductMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblIssueProductMouseClicked

    }//GEN-LAST:event_tblIssueProductMouseClicked

    private void btncancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelActionPerformed
        VMain m = new VMain();
        this.setVisible(false);
        m.setVisible(true);
    }//GEN-LAST:event_btncancelActionPerformed

    private void txtCIDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCIDKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            String cid = txtCID.getText().trim();
            try {
                ResultSet rs = controller.getCustomerName(cid);
                if (rs.next()) {
                    txtCN.setText(rs.getString("name"));
                } else {
                    showError("Customer not found");
                }
            } catch (SQLException e) {
                showError("DB error: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_txtCIDKeyPressed

    private void txtTOTpriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTOTpriceKeyPressed

    }//GEN-LAST:event_txtTOTpriceKeyPressed

    private void txtCNKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCNKeyPressed

    }//GEN-LAST:event_txtCNKeyPressed
 
    private void txtPIDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPIDKeyPressed
         
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            String pid = txtPID.getText().trim();
            try {
                ResultSet rs = controller.getProductInfo(pid);
                if (rs.next()) {
                    txtPN.setText(rs.getString("pname"));
                    unitPrice = rs.getDouble("price");
                    txtTOTprice.setText("");
                } else {
                    showError("Product not found");
                }
            } catch (SQLException e) {
                showError("DB error: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_txtPIDKeyPressed

    private void txtPIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPIDActionPerformed

    }//GEN-LAST:event_txtPIDActionPerformed

    private void txtPNKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPNKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPNKeyPressed

    private void cmbvolumeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbvolumeActionPerformed
        
    try {
            int volume = Integer.parseInt(cmbvolume.getSelectedItem().toString());
            txtTOTprice.setText(String.valueOf(volume * unitPrice));
        } catch (NumberFormatException e) {
            showError("Invalid volume");
        }
    
    }//GEN-LAST:event_cmbvolumeActionPerformed
             
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {             
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser DSissuedate;
    private javax.swing.JButton btnadd;
    private javax.swing.JButton btncancel;
    private javax.swing.JComboBox<String> cmbvolume;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblIssueProduct;
    private javax.swing.JTextField txtCID;
    private javax.swing.JTextField txtCN;
    private javax.swing.JTextField txtPID;
    private javax.swing.JTextField txtPN;
    private javax.swing.JTextField txtTOTprice;
    // End of variables declaration//GEN-END:variables
}
