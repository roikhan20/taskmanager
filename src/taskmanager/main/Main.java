package taskmanager.main;

import taskmanager.view.FormLogin;

public class Main {
    public static void main(String[] args) {
        // Set Nimbus Look & Feel
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // tetap pakai L&F default jika Nimbus tidak tersedia
        }

        java.awt.EventQueue.invokeLater(() -> new FormLogin().setVisible(true));
    }
}
