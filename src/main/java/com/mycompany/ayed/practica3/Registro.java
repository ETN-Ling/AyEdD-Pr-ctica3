package com.mycompany.ayed.practica3;

public class Registro extends javax.swing.JFrame {
    private Cola registro;
    public Registro() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        Mostrador2 = new javax.swing.JLabel();
        Mostrador3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jPanel2.setBackground(new java.awt.Color(51, 204, 255));

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField1.setText("Registro de Autos atendidos:");
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jTextField2.setText("# | Tamaño | Servicio           | Preferente | Hora de Salida");

        jTextField3.setText("# | Tamaño | Servicio           | Preferente | Hora de Salida");

        Mostrador2.setBackground(new java.awt.Color(204, 255, 255));
        Mostrador2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Mostrador2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Mostrador2.setOpaque(true);

        Mostrador3.setBackground(new java.awt.Color(204, 255, 255));
        Mostrador3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Mostrador3.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Mostrador3.setOpaque(true);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(Mostrador3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTextField2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField3)
                            .addComponent(Mostrador2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField2, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addComponent(jTextField3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Mostrador2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Mostrador3, javax.swing.GroupLayout.DEFAULT_SIZE, 408, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Registro().setVisible(true);
            }
        }); 
    }
    
    public void mostrarRegistro(Cola registro){
        Cola r=registro;
        int tamaño=r.getTamaño();
        Auto auto;
        for(int i=0;i<tamaño;i++){
            auto=(Auto) registro.eliminar();
            if(i>=32){
                if(auto.getServicio()==1){
                    if(auto.getMins()<10){
                        Mostrador2.setText("<html>"+this.Mostrador2.getText()+"<br>#"+(i+1)+" | "+auto.getTamaño()+" | "+
                        "Aspirado       | "+auto.getPreferente()+" | "+auto.getHoras()+":0"+auto.getMins()+"<html>");
                    }else{
                        Mostrador2.setText("<html>"+this.Mostrador2.getText()+"<br>#"+(i+1)+" | "+auto.getTamaño()+" | "+
                        "Aspirado       | "+auto.getPreferente()+" | "+auto.getHoras()+":"+auto.getMins()+"<html>");
                    }
                }else{
                    if(auto.getMins()<10){
                        Mostrador2.setText("<html>"+this.Mostrador2.getText()+"<br>#"+(i+1)+" | "+auto.getTamaño()+" | "+
                        "Secado Express | "+auto.getPreferente()+" | "+auto.getHoras()+":0"+auto.getMins()+"<html>");
                    }else{
                        Mostrador2.setText("<html>"+this.Mostrador2.getText()+"<br>#"+(i+1)+" | "+auto.getTamaño()+" | "+
                        "Secado Express | "+auto.getPreferente()+" | "+auto.getHoras()+":"+auto.getMins()+"<html>"); 
                    }
                }
            }else{
                if(auto.getServicio()==1){
                    if(auto.getMins()<10){
                        Mostrador3.setText("<html>"+this.Mostrador3.getText()+"<br>#"+(i+1)+" | "+auto.getTamaño()+" | "+
                        "Aspirado       | "+auto.getPreferente()+" | "+auto.getHoras()+":0"+auto.getMins()+"<html>");
                    }else{
                        Mostrador3.setText("<html>"+this.Mostrador3.getText()+"<br>#"+(i+1)+" | "+auto.getTamaño()+" | "+
                        "Aspirado       | "+auto.getPreferente()+" | "+auto.getHoras()+":"+auto.getMins()+"<html>");
                    }
                }else{
                    if(auto.getMins()<10){
                        Mostrador3.setText("<html>"+this.Mostrador3.getText()+"<br>#"+(i+1)+" | "+auto.getTamaño()+" | "+
                        "Secado Express | "+auto.getPreferente()+" | "+auto.getHoras()+":0"+auto.getMins()+"<html>");
                    }else{
                       Mostrador3.setText("<html>"+this.Mostrador3.getText()+"<br>#"+(i+1)+" | "+auto.getTamaño()+" | "+
                        "Secado Express | "+auto.getPreferente()+" | "+auto.getHoras()+":"+auto.getMins()+"<html>"); 
                    }
                }
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Mostrador2;
    private javax.swing.JLabel Mostrador3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration//GEN-END:variables
}
