/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package managementApp;

import java.awt.Color;

/**
 *
 * @author WEB1-32
 */
public class LogIn extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LogIn.class.getName());

    private int mouseX, mouseY;
    /**
     * Creates new form LogIn
     */
    public LogIn() {
        
        initComponents();
        this.setLocationRelativeTo(null);
        this.setBackground(new Color(0,0,0,0));
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLayeredPane3 = new javax.swing.JLayeredPane();
        closeButton = new javax.swing.JLayeredPane();
        jLabel1 = new javax.swing.JLabel();
        LnFLine = new javax.swing.JLayeredPane();
        jLayeredPane1 = new javax.swing.JLayeredPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(null);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLayeredPane3.setBackground(new java.awt.Color(255, 255, 255));
        jLayeredPane3.setOpaque(true);
        jLayeredPane3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        closeButton.setBackground(new java.awt.Color(49, 55, 57));
        closeButton.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(173, 40, 49)));
        closeButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        closeButton.setOpaque(true);
        closeButton.setPreferredSize(new java.awt.Dimension(32, 32));
        closeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                closeButtonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                closeButtonMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                closeButtonMousePressed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(172, 167, 167));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("X");

        closeButton.setLayer(jLabel1, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout closeButtonLayout = new javax.swing.GroupLayout(closeButton);
        closeButton.setLayout(closeButtonLayout);
        closeButtonLayout.setHorizontalGroup(
            closeButtonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
        );
        closeButtonLayout.setVerticalGroup(
            closeButtonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(closeButtonLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLayeredPane3.add(closeButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 0, 30, 30));

        LnFLine.setBackground(new java.awt.Color(49, 55, 57));
        LnFLine.setOpaque(true);
        LnFLine.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                LnFLineMouseDragged(evt);
            }
        });
        LnFLine.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                LnFLineMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                LnFLineMouseReleased(evt);
            }
        });

        javax.swing.GroupLayout LnFLineLayout = new javax.swing.GroupLayout(LnFLine);
        LnFLine.setLayout(LnFLineLayout);
        LnFLineLayout.setHorizontalGroup(
            LnFLineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 570, Short.MAX_VALUE)
        );
        LnFLineLayout.setVerticalGroup(
            LnFLineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLayeredPane3.add(LnFLine, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 570, 30));

        getContentPane().add(jLayeredPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 600, 440));

        jLayeredPane1.setBackground(new java.awt.Color(160, 170, 169));
        jLayeredPane1.setOpaque(true);

        javax.swing.GroupLayout jLayeredPane1Layout = new javax.swing.GroupLayout(jLayeredPane1);
        jLayeredPane1.setLayout(jLayeredPane1Layout);
        jLayeredPane1Layout.setHorizontalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 580, Short.MAX_VALUE)
        );
        jLayeredPane1Layout.setVerticalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 420, Short.MAX_VALUE)
        );

        getContentPane().add(jLayeredPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void closeButtonMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeButtonMousePressed
        
        this.dispose();
    }//GEN-LAST:event_closeButtonMousePressed

    private void closeButtonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeButtonMouseExited
        
        closeButton.setBackground(new Color(37,9,2));
    }//GEN-LAST:event_closeButtonMouseExited

    private void closeButtonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeButtonMouseEntered
        
        closeButton.setBackground(new Color(173,40,49));
    }//GEN-LAST:event_closeButtonMouseEntered

    private void LnFLineMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LnFLineMouseReleased
       
    }//GEN-LAST:event_LnFLineMouseReleased

    private void LnFLineMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LnFLineMousePressed
        //Checks where the mouse is in the window app
        mouseX = evt.getX(); 
        mouseY = evt.getY();
    }//GEN-LAST:event_LnFLineMousePressed

    private void LnFLineMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LnFLineMouseDragged
       
        //This one check where the mouse is relative to the PHYSICAL MONITOR/SCREEN
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        /*We do this operation so the mouse doest tp to the 0,0 coord of the window app
        It also help keep the mouse on the exact same spot while moving the window around
        why? if the window is at 0,0 on the screen, we click the 50,0 on the window and 
        move it to 500 on the screen, the mouse while have a relative position, keeping it
        at 50 pixels inside (450)
        */
        this.setLocation(x - mouseX , y - mouseY );
    }//GEN-LAST:event_LnFLineMouseDragged

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new LogIn().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane LnFLine;
    private javax.swing.JLayeredPane closeButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JLayeredPane jLayeredPane3;
    // End of variables declaration//GEN-END:variables
}
