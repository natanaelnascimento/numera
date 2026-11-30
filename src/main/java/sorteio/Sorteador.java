package sorteio;

import java.util.ArrayList;
import java.util.Random;

public class Sorteador {
   private int numeroInicial = Integer.MIN_VALUE;
   private int numeroFinal = Integer.MAX_VALUE;
   private int ultimoSorteado;
   private ArrayList sorteados = new ArrayList();
   Random random = new Random();

   public Sorteador() {
   }

   public Sorteador(int numeroInicial, int numeroFinal) {
      this.setNumeroInicial(numeroInicial);
      this.setNumeroFinal(numeroFinal);
   }

   public int getNumeroFinal() {
      return this.numeroFinal;
   }

   public void setNumeroFinal(int numeroFinal) {
      if (numeroFinal <= this.numeroInicial) {
         throw new IllegalArgumentException("O número final deve ser maior que número inicial");
      } else {
         this.numeroFinal = numeroFinal;
      }
   }

   public int getNumeroInicial() {
      return this.numeroInicial;
   }

   public void setNumeroInicial(int numeroInicial) {
      if (numeroInicial >= this.numeroFinal) {
         throw new IllegalArgumentException("O número inicial deve ser menor que número final");
      } else {
         this.numeroInicial = numeroInicial;
      }
   }

   public Integer getUltimoNumeroSorteado() {
      return null == this.sorteados ? null : (Integer)this.sorteados.get(this.sorteados.size() - 1);
   }

   public Sorteio sortear() {
      if (!this.numeroDisponivel()) {
         throw new IllegalStateException("Não há mais números disponíveis");
      } else {
         int sorteado;
         for(sorteado = this.sortearNumero(); this.sorteados.contains(sorteado); sorteado = this.sortearNumero()) {
         }

         this.sorteados.add(sorteado);
         this.ultimoSorteado = sorteado;
         return new NumeroSorteado(sorteado, this.numeroInicial, this.numeroFinal);
      }
   }

   public boolean vazio() {
      return this.sorteados.isEmpty();
   }

   public void removerNumeroSorteado(Integer numero) {
      this.sorteados.remove(numero);
   }

   public ArrayList getNumerosSorteados() {
      return new ArrayList(this.sorteados);
   }

   public void reiniciarNumerosSorteados() {
      this.sorteados.clear();
   }

   private int sortearNumero() {
      int dif = this.numeroFinal - this.numeroInicial + 1;
      return this.random.nextInt(dif) + this.numeroInicial;
   }

   private boolean numeroDisponivel() {
      for(int i = this.numeroInicial; i <= this.numeroFinal; ++i) {
         if (!this.sorteados.contains(i)) {
            return true;
         }
      }

      return false;
   }

   private class NumeroSorteado implements Sorteio {
      private int numeroSorteado;
      private int numeroInicial;
      private int numeroFinal;

      public NumeroSorteado(int numeroSorteado, int numeroIncial, int numeroFinal) {
         this.numeroSorteado = numeroSorteado;
         this.numeroInicial = numeroIncial;
         this.numeroFinal = numeroFinal;
      }

      public int getNumeroSorteado() {
         return this.numeroSorteado;
      }

      public int getNumeroInicial() {
         return this.numeroInicial;
      }

      public int getNumeroFinal() {
         return this.numeroFinal;
      }
   }
}
