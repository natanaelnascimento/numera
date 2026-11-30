package sorteio;

import java.awt.Component;

public class SorteioDeNumeros {
   public static void main(String[] args) {
      JanelaSorteio sorteio = new JanelaSorteio();
      Config config = new Config(sorteio);
      Mostrador mSorteio = new Mostrador(sorteio);
      Mostrador mConfig = new Mostrador(config);
      mSorteio.setMaximized(true);
      mSorteio.setTela(1);
      mConfig.setTela(0);
      mSorteio.ajustar();
      mConfig.ajustar();
      config.setLocationRelativeTo((Component)null);
      sorteio.setVisible(true);
      config.setVisible(true);
   }
}
