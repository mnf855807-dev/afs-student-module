package afs.student;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.*;
import javax.swing.JOptionPane;

public class StudentCommentForm extends javax.swing.JFrame {
    public StudentCommentForm() {
    initComponents();
    this.setLocationRelativeTo(null); // centers the Jframe
    loadClasses();
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmbClasses = new javax.swing.JComboBox<>();
        btnSubmit = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtComment = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        cmbClasses.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbClasses.setMaximumSize(new java.awt.Dimension(300, 150));
        cmbClasses.setPreferredSize(new java.awt.Dimension(200, 35));
        cmbClasses.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbClassesActionPerformed(evt);
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);
        getContentPane().add(cmbClasses, gbc);

        btnSubmit.setText("Submit");
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
            }
        });
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 10, 10, 10);
        getContentPane().add(btnSubmit, gbc);

        btnBack.setText("← Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(10, 10, 10, 10);
        getContentPane().add(btnBack, gbc);

        txtComment.setColumns(20);
        txtComment.setRows(5);
        jScrollPane1.setViewportView(txtComment);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);
        getContentPane().add(jScrollPane1, gbc);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        new StudentDashboard().setVisible(true);
        this.dispose();        
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
        try {
            String classId = cmbClasses.getSelectedItem().toString();
            String comment = txtComment.getText();

            if (comment.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please write a comment.");
                return;
            }

            String result = afs.FileAPI.submitComment(String.valueOf(afs.DataStore.logInUserID), classId, comment);

            JOptionPane.showMessageDialog(this, result);
            if (!result.startsWith("e")) {
                txtComment.setText("");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.toString());
        }
    }//GEN-LAST:event_btnSubmitActionPerformed

    private void cmbClassesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbClassesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbClassesActionPerformed

    private void loadClasses() {
        cmbClasses.removeAllItems();
        for (afs.ClassData cd : afs.DataStore.classes) {
            if (afs.FileAPI.checkRegisteration(String.valueOf(afs.DataStore.logInUserID), String.valueOf(cd.getId()))) {
                cmbClasses.addItem(String.valueOf(cd.getId()));
            }
        }
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JComboBox<String> cmbClasses;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtComment;
    // End of variables declaration//GEN-END:variables
}
