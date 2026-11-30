package sorteio;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class JanelaSorteio extends JFrame {
   private SorteioRunnable runnableAtual;
   private ImageIcon logo;
   private JLabel num;

   public JanelaSorteio() {
      try {
         for(UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
               UIManager.setLookAndFeel(info.getClassName());
               break;
            }
         }
      } catch (ClassNotFoundException ex) {
         Logger.getLogger(JanelaSorteio.class.getName()).log(Level.SEVERE, (String)null, ex);
      } catch (InstantiationException ex) {
         Logger.getLogger(JanelaSorteio.class.getName()).log(Level.SEVERE, (String)null, ex);
      } catch (IllegalAccessException ex) {
         Logger.getLogger(JanelaSorteio.class.getName()).log(Level.SEVERE, (String)null, ex);
      } catch (UnsupportedLookAndFeelException ex) {
         Logger.getLogger(JanelaSorteio.class.getName()).log(Level.SEVERE, (String)null, ex);
      }

      this.initComponents();
   }

   private void initComponents() {
      this.num = new JLabel();
      this.setDefaultCloseOperation(3);
      this.setTitle("Sorteio de Números");
      this.setMinimumSize(new Dimension(800, 600));
      this.setPreferredSize(new Dimension(800, 600));
      this.num.setBackground(new Color(250, 250, 250));
      this.num.setForeground(new Color(35, 45, 60));
      this.num.setFont(new Font("SansSerif", 0, 38));
      this.num.setHorizontalAlignment(0);
      this.num.setText("Aguardando sorteio");
      this.num.setOpaque(true);
      this.getContentPane().setLayout(new BorderLayout());
      this.getContentPane().add(this.num, BorderLayout.CENTER);
      this.pack();
   }

   private int sortearNumero(int numeroInicial, int numeroFinal) {
      int dif = numeroFinal - numeroInicial + 1;
      return (new Random()).nextInt(dif) + numeroInicial;
   }

   private void interromperAtual() {
      if (null != this.runnableAtual) {
         this.runnableAtual.interromper();
      }

   }

   public void ocultar() {
      this.interromperAtual();
      this.num.setFont(new Font("SansSerif", 0, 38));
      this.num.setText(this.logo == null ? "Aguardando sorteio" : null);
      this.num.setIcon(this.logo);
   }

   public void definirLogotipo(ImageIcon logo) {
      if (logo == null) {
         this.logo = null;
      } else {
         Image imagem = logo.getImage();
         int larguraOriginal = logo.getIconWidth();
         int alturaOriginal = logo.getIconHeight();
         double escala = Math.min(1.0, Math.min(640.0 / larguraOriginal, 440.0 / alturaOriginal));
         int largura = Math.max(1, (int)(larguraOriginal * escala));
         int altura = Math.max(1, (int)(alturaOriginal * escala));
         this.logo = new ImageIcon(imagem.getScaledInstance(largura, altura, Image.SCALE_SMOOTH));
      }

      this.ocultar();
   }

   public void mostrar(Sorteio sorteio) {
      this.interromperAtual();
      this.runnableAtual = new SorteioRunnable(sorteio);
      Thread tSorteioAtual = new Thread(this.runnableAtual);
      tSorteioAtual.start();
   }

   private void mostrarNumero(int numero) {
      this.num.setFont(new Font("Monospaced", 1, 200));
      this.num.setIcon((Icon)null);
      this.num.setText(String.valueOf(numero));
   }

   private class SorteioRunnable implements Runnable {
      private boolean executando;
      private Sorteio sorteio;

      public SorteioRunnable(Sorteio sorteio) {
         this.sorteio = sorteio;
      }

      public void interromper() {
         this.executando = false;
      }

      public void run() {
         int repet = (new Random()).nextInt(30);
         repet += 10;
         int maxSleep = 350;
         int coefSleep = maxSleep / repet;
         int sleeper = coefSleep;
         this.executando = true;

         for(int i = 0; i < repet; ++i) {
            if (!this.executando) {
               return;
            }

            int sort = JanelaSorteio.this.sortearNumero(this.sorteio.getNumeroInicial(), this.sorteio.getNumeroFinal());
            if (!this.executando) {
               return;
            }

            JanelaSorteio.this.mostrarNumero(sort);
            sleeper += coefSleep;

            try {
               Thread.sleep((long)sleeper);
            } catch (InterruptedException ex) {
               Logger.getLogger(JanelaSorteio.class.getName()).log(Level.SEVERE, (String)null, ex);
            }
         }

         this.executando = false;
         JanelaSorteio.this.num.setText(String.valueOf(this.sorteio.getNumeroSorteado()));
      }
   }
}
