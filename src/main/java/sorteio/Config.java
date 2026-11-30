package sorteio;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import java.util.prefs.Preferences;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.AbstractListModel;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class Config extends JFrame {
   private static final String CHAVE_LOGOTIPO = "logotipo-apresentacao";
   private Sorteador sorteador = new Sorteador();
   private Preferences preferencias = Preferences.userNodeForPackage(Config.class);
   private JanelaSorteio janelaSorteio;
   private JLabel barraAzul;
   private JLabel barraVerde;
   private JButton btnOcultar;
   private JButton btnReiniciar;
   private JButton btnRemover;
   private JButton btnSortear;
   private JSpinner fim;
   private JSpinner inicio;
   private JLabel lblNumFinal;
   private JLabel lblNumInicial;
   private JLabel lblSorteados;
   private JLabel lblUltimo;
   private JPanel logo;
   private JLabel lblImagemSelecionada;
   private JButton btnSelecionarImagem;
   private JButton btnRemoverImagem;
   private JList lstSorteados;
   private JScrollPane scrlSorteados;
   private JSeparator sepH;
   private JSeparator sepV;

   public Config(JanelaSorteio janelaSorteio) {
      this.janelaSorteio = janelaSorteio;

      try {
         for(UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
               UIManager.setLookAndFeel(info.getClassName());
               break;
            }
         }
      } catch (ClassNotFoundException ex) {
         Logger.getLogger(Config.class.getName()).log(Level.SEVERE, (String)null, ex);
      } catch (InstantiationException ex) {
         Logger.getLogger(Config.class.getName()).log(Level.SEVERE, (String)null, ex);
      } catch (IllegalAccessException ex) {
         Logger.getLogger(Config.class.getName()).log(Level.SEVERE, (String)null, ex);
      } catch (UnsupportedLookAndFeelException ex) {
         Logger.getLogger(Config.class.getName()).log(Level.SEVERE, (String)null, ex);
      }

      this.initComponents();
      this.carregarLogotipoSalvo();
   }

   private void initComponents() {
      this.inicio = new JSpinner();
      this.fim = new JSpinner();
      this.lblNumInicial = new JLabel();
      this.lblNumFinal = new JLabel();
      this.scrlSorteados = new JScrollPane();
      this.lstSorteados = new JList();
      this.lblSorteados = new JLabel();
      this.sepV = new JSeparator();
      this.barraAzul = new JLabel();
      this.barraVerde = new JLabel();
      this.logo = new JPanel(new GridLayout(3, 1, 0, 4));
      this.lblImagemSelecionada = new JLabel("Nenhuma imagem selecionada", JLabel.CENTER);
      this.btnSelecionarImagem = new JButton("Selecionar imagem");
      this.btnRemoverImagem = new JButton("Usar tela sem imagem");
      this.sepH = new JSeparator();
      this.btnRemover = new JButton();
      this.btnReiniciar = new JButton();
      this.btnOcultar = new JButton();
      this.btnSortear = new JButton();
      this.lblUltimo = new JLabel();
      this.setDefaultCloseOperation(3);
      this.setTitle("Sorteio de Números");
      this.setBackground(new Color(250, 250, 250));
      this.setResizable(false);
      this.inicio.setFont(new Font("Monospaced", 0, 16));
      this.inicio.setModel(new SpinnerNumberModel(1, 1, (Comparable)null, 1));
      this.inicio.setToolTipText("Número mínimo a ser sorteado");
      this.inicio.addChangeListener(new ChangeListener() {
         public void stateChanged(ChangeEvent evt) {
            Config.this.inicioStateChanged(evt);
         }
      });
      this.fim.setFont(new Font("Monospaced", 0, 16));
      this.fim.setModel(new SpinnerNumberModel(50, 2, (Comparable)null, 1));
      this.fim.setToolTipText("Número máximo a ser sorteado");
      this.fim.addChangeListener(new ChangeListener() {
         public void stateChanged(ChangeEvent evt) {
            Config.this.fimStateChanged(evt);
         }
      });
      this.lblNumInicial.setFont(new Font("SansSerif", 0, 16));
      this.lblNumInicial.setText("Número inicial:");
      this.lblNumFinal.setFont(new Font("SansSerif", 0, 16));
      this.lblNumFinal.setText("Número final:");
      this.lstSorteados.setFont(new Font("Monospaced", 0, 16));
      this.lstSorteados.setModel(new AbstractListModel() {
         String[] strings = new String[]{"Nenhum"};

         public int getSize() {
            return this.strings.length;
         }

         public Object getElementAt(int i) {
            return this.strings[i];
         }
      });
      DefaultListCellRenderer cr = (DefaultListCellRenderer)this.lstSorteados.getCellRenderer();
      cr.setHorizontalAlignment(0);
      this.lstSorteados.setSelectionMode(0);
      this.lstSorteados.setToolTipText("Números sorteados");
      this.scrlSorteados.setViewportView(this.lstSorteados);
      this.lblSorteados.setFont(new Font("SansSerif", 0, 16));
      this.lblSorteados.setHorizontalAlignment(0);
      this.lblSorteados.setText("Números sorteados");
      this.sepV.setOrientation(1);
      this.barraAzul.setBackground(new Color(250, 250, 250));
      this.barraAzul.setFont(new Font("Monospaced", 0, 48));
      this.barraAzul.setHorizontalAlignment(0);
      this.barraAzul.setText(" ");
      this.barraAzul.setOpaque(false);
      this.barraVerde.setBackground(new Color(250, 250, 250));
      this.barraVerde.setFont(new Font("Monospaced", 0, 48));
      this.barraVerde.setHorizontalAlignment(0);
      this.barraVerde.setText(" ");
      this.barraVerde.setOpaque(false);
      this.logo.add(this.lblImagemSelecionada);
      this.logo.add(this.btnSelecionarImagem);
      this.logo.add(this.btnRemoverImagem);
      this.btnSelecionarImagem.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            Config.this.selecionarImagemActionPerformed(evt);
         }
      });
      this.btnRemoverImagem.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            Config.this.removerImagemActionPerformed(evt);
         }
      });
      this.btnRemover.setFont(new Font("SansSerif", 0, 11));
      this.btnRemover.setText("Remover");
      this.btnRemover.setToolTipText("Tornar o número selecionado disponível para ser sorteado novamente");
      this.btnRemover.setEnabled(false);
      this.btnRemover.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            Config.this.btnRemoverActionPerformed(evt);
         }
      });
      this.btnReiniciar.setFont(new Font("SansSerif", 0, 11));
      this.btnReiniciar.setText("Reiniciar");
      this.btnReiniciar.setToolTipText("Tornar os números sorteados disponíveis para serem sorteados novamente");
      this.btnReiniciar.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            Config.this.btnReiniciarActionPerformed(evt);
         }
      });
      this.btnOcultar.setFont(new Font("SansSerif", 0, 11));
      this.btnOcultar.setText("Ocultar");
      this.btnOcultar.setToolTipText("Ocultar a visualização do número sorteado");
      this.btnOcultar.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            Config.this.btnOcultarActionPerformed(evt);
         }
      });
      this.btnSortear.setFont(new Font("SansSerif", 0, 11));
      this.btnSortear.setText("Sortear");
      this.btnSortear.setToolTipText("Sortear um número disponível");
      this.btnSortear.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent evt) {
            Config.this.btnSortearActionPerformed(evt);
         }
      });
      this.lblUltimo.setBackground(new Color(255, 255, 255));
      this.lblUltimo.setFont(new Font("Monospaced", 0, 16));
      this.lblUltimo.setHorizontalAlignment(0);
      this.lblUltimo.setText("Nenhum");
      this.lblUltimo.setToolTipText("Último número sorteado");
      this.lblUltimo.setBorder(BorderFactory.createLineBorder(new Color(160, 160, 160)));
      this.lblUltimo.setOpaque(true);
      GroupLayout layout = new GroupLayout(this.getContentPane());
      this.getContentPane().setLayout(layout);
      layout.setHorizontalGroup(layout.createParallelGroup(Alignment.LEADING).addComponent(this.barraVerde, -1, -1, 32767).addGroup(layout.createSequentialGroup().addGap(18, 18, 18).addGroup(layout.createParallelGroup(Alignment.LEADING, false).addComponent(this.lblSorteados, -1, -1, 32767).addComponent(this.scrlSorteados).addComponent(this.btnRemover, -1, -1, 32767).addComponent(this.lblUltimo, Alignment.TRAILING, -1, -1, 32767)).addGap(18, 18, 18).addComponent(this.sepV, -2, 2, -2).addGap(18, 18, 18).addGroup(layout.createParallelGroup(Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(this.btnReiniciar, -2, 87, -2).addPreferredGap(ComponentPlacement.RELATED).addComponent(this.btnOcultar, -2, 87, -2).addPreferredGap(ComponentPlacement.RELATED).addComponent(this.btnSortear, -1, 91, 32767)).addComponent(this.logo).addComponent(this.sepH, -2, 275, -2).addGroup(layout.createParallelGroup(Alignment.TRAILING).addGroup(layout.createSequentialGroup().addComponent(this.lblNumFinal).addGap(21, 21, 21).addComponent(this.fim, -2, 163, -2)).addGroup(layout.createSequentialGroup().addComponent(this.lblNumInicial).addPreferredGap(ComponentPlacement.UNRELATED).addComponent(this.inicio, -2, 163, -2)))).addContainerGap(18, 32767)).addComponent(this.barraAzul, -1, -1, 32767));
      layout.setVerticalGroup(layout.createParallelGroup(Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(this.barraAzul).addGap(20, 20, 20).addGroup(layout.createParallelGroup(Alignment.TRAILING, false).addGroup(layout.createSequentialGroup().addComponent(this.lblSorteados).addPreferredGap(ComponentPlacement.UNRELATED).addComponent(this.lblUltimo, -2, 34, -2).addPreferredGap(ComponentPlacement.UNRELATED).addComponent(this.scrlSorteados, -2, 0, 32767).addPreferredGap(ComponentPlacement.UNRELATED).addComponent(this.btnRemover)).addGroup(Alignment.LEADING, layout.createSequentialGroup().addComponent(this.logo).addGap(18, 18, 18).addComponent(this.sepH, -2, 9, -2).addPreferredGap(ComponentPlacement.UNRELATED).addGroup(layout.createParallelGroup(Alignment.BASELINE).addComponent(this.inicio, -2, -1, -2).addComponent(this.lblNumInicial)).addGap(18, 18, 18).addGroup(layout.createParallelGroup(Alignment.BASELINE).addComponent(this.fim, -2, -1, -2).addComponent(this.lblNumFinal)).addPreferredGap(ComponentPlacement.RELATED, -1, 32767).addGroup(layout.createParallelGroup(Alignment.BASELINE).addComponent(this.btnReiniciar).addComponent(this.btnOcultar).addComponent(this.btnSortear))).addComponent(this.sepV, Alignment.LEADING, -2, 248, -2)).addPreferredGap(ComponentPlacement.RELATED, 18, 32767).addComponent(this.barraVerde)));
      this.pack();
   }

   private void carregarLogotipoSalvo() {
      String caminho = this.preferencias.get(CHAVE_LOGOTIPO, "");
      if (caminho.isEmpty()) {
         return;
      }

      File arquivo = new File(caminho);
      ImageIcon imagem = new ImageIcon(caminho);
      if (arquivo.isFile() && imagem.getIconWidth() > 0 && imagem.getIconHeight() > 0) {
         this.janelaSorteio.definirLogotipo(imagem);
         this.lblImagemSelecionada.setText(arquivo.getName());
         this.lblImagemSelecionada.setToolTipText(caminho);
      } else {
         this.preferencias.remove(CHAVE_LOGOTIPO);
      }
   }

   private void selecionarImagemActionPerformed(ActionEvent evt) {
      JFileChooser seletor = new JFileChooser();
      seletor.setDialogTitle("Selecionar imagem para a tela de apresentação");
      seletor.setFileFilter(new FileNameExtensionFilter(
              "Imagens PNG, JPEG, GIF ou BMP", "png", "jpg", "jpeg", "gif", "bmp"));
      if (seletor.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
         File arquivo = seletor.getSelectedFile();
         ImageIcon imagem = new ImageIcon(arquivo.getAbsolutePath());
         if (imagem.getIconWidth() > 0 && imagem.getIconHeight() > 0) {
            this.janelaSorteio.definirLogotipo(imagem);
            this.preferencias.put(CHAVE_LOGOTIPO, arquivo.getAbsolutePath());
            this.lblImagemSelecionada.setText(arquivo.getName());
            this.lblImagemSelecionada.setToolTipText(arquivo.getAbsolutePath());
         } else {
            JOptionPane.showMessageDialog(this, "Não foi possível abrir a imagem selecionada.",
                    "Sorteio de Números", JOptionPane.ERROR_MESSAGE);
         }
      }
   }

   private void removerImagemActionPerformed(ActionEvent evt) {
      this.preferencias.remove(CHAVE_LOGOTIPO);
      this.janelaSorteio.definirLogotipo(null);
      this.lblImagemSelecionada.setText("Nenhuma imagem selecionada");
      this.lblImagemSelecionada.setToolTipText(null);
   }

   private void exibirSorteados() {
      ArrayList<Integer> sorteados = this.sorteador.getNumerosSorteados();
      Collections.sort(sorteados);
      DefaultListModel model = new DefaultListModel();
      if (sorteados.isEmpty()) {
         model.addElement("Nenhum");
         this.lblUltimo.setText("Nenhum");
      } else {
         for(Integer temp : sorteados) {
            model.addElement(temp);
         }

         this.lblUltimo.setText(String.valueOf(this.sorteador.getUltimoNumeroSorteado()));
      }

      this.lstSorteados.setModel(model);
      if (this.sorteador.vazio()) {
         this.btnRemover.setEnabled(false);
      } else {
         int index = sorteados.indexOf(this.sorteador.getUltimoNumeroSorteado());
         this.lstSorteados.setSelectedIndex(index);
         this.lstSorteados.ensureIndexIsVisible(index);
         this.btnRemover.setEnabled(true);
      }

   }

   private void btnRemoverActionPerformed(ActionEvent evt) {
      if (this.sorteador.vazio()) {
         JOptionPane.showMessageDialog(this, "Nenhum número disponível!", "Sorteio de Números", 1);
      } else if (this.lstSorteados.isSelectionEmpty()) {
         JOptionPane.showMessageDialog(this, "Selecione o número a ser removido!", "Sorteio de Números", 1);
      } else {
         Integer num = (Integer)this.lstSorteados.getSelectedValue();
         this.sorteador.removerNumeroSorteado(num);
         this.exibirSorteados();
      }
   }

   private void btnReiniciarActionPerformed(ActionEvent evt) {
      this.sorteador.reiniciarNumerosSorteados();
      this.exibirSorteados();
   }

   private void btnOcultarActionPerformed(ActionEvent evt) {
      this.janelaSorteio.ocultar();
   }

   private void btnSortearActionPerformed(ActionEvent evt) {
      try {
         int numIni = Integer.parseInt(this.inicio.getValue().toString());
         int numFim = Integer.parseInt(this.fim.getValue().toString());
         this.sorteador.setNumeroInicial(numIni);
         this.sorteador.setNumeroFinal(numFim);
         Sorteio sorteio = this.sorteador.sortear();
         this.janelaSorteio.mostrar(sorteio);
         this.exibirSorteados();
      } catch (IllegalStateException | IllegalArgumentException e) {
         JOptionPane.showMessageDialog(this, ((RuntimeException)e).getMessage(), "Sorteio de Números", 1);
      }

   }

   private void inicioStateChanged(ChangeEvent evt) {
      int numIni = Integer.parseInt(this.inicio.getValue().toString());
      int numFim = Integer.parseInt(this.fim.getValue().toString());
      if (numIni >= numFim) {
         this.fim.setValue(numIni + 1);
      }

   }

   private void fimStateChanged(ChangeEvent evt) {
      int numIni = Integer.parseInt(this.inicio.getValue().toString());
      int numFim = Integer.parseInt(this.fim.getValue().toString());
      if (numFim <= numIni && numIni > 1) {
         this.inicio.setValue(numFim - 1);
      }

   }
}
