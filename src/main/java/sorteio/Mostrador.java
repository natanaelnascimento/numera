package sorteio;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Window;
import javax.swing.JFrame;

public class Mostrador {
   private JFrame frame;
   private int tela;
   private boolean maximized;

   public Mostrador(JFrame frame) {
      this.setFrame(frame);
   }

   public JFrame getFrame() {
      return this.frame;
   }

   private void setFrame(JFrame frame) {
      this.frame = frame;
   }

   public boolean isMaximized() {
      return this.maximized;
   }

   public void setMaximized(boolean maximized) {
      this.maximized = maximized;
   }

   public int getTela() {
      return this.tela;
   }

   public void setTela(int tela) {
      this.tela = tela;
   }

   public void ajustar() {
      JFrame jfTelaSec = new JFrame();
      GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
      GraphicsDevice[] devices = ge.getScreenDevices();
      if (devices.length > this.tela) {
         GraphicsDevice device = devices[this.tela];
         device.setFullScreenWindow(jfTelaSec);
         jfTelaSec.setVisible(false);
         int width = jfTelaSec.getWidth();
         int height = jfTelaSec.getHeight();
         int xx = (int)jfTelaSec.getLocation().getX();
         int yy = (int)jfTelaSec.getLocation().getY();
         device.setFullScreenWindow((Window)null);
         jfTelaSec.setSize(width, height);
         this.frame.setLocation(xx, yy);
      }

      if (this.maximized) {
         this.frame.setExtendedState(6);
      }

   }
}
