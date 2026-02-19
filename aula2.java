import java.util.Scanner;

class  Carta{
    int dado;
    Carta ant, prox;

    Carta(int valor) {
        this.dado = valor;
    }
}
class EstruturaDeque {
    int qtd;
    Carta inicio, fim;

    public void inserirAtras(int x) {
        this.qtd++;
        Carta novo = new Carta(x);
        novo.ant = this.fim;
        if (this.fim != null) this.fim.prox = novo;
        this.fim = novo;
        if (this.inicio == null) this.inicio = this.fim;
    }

    public void removerFrente() {
        if (this.qtd > 0) {
            this.qtd--;
            this.inicio = this.inicio.prox;
            if (this.inicio != null) this.inicio.ant = null;
            else this.fim = null;
        }
    }

    public int pegarFrente() {
        return this.inicio.dado;
    }

    public int total() {
        return this.qtd;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int limite = sc.nextInt();
            if (limite == 0) break;

            EstruturaDeque deck = new EstruturaDeque();

            for (int i = 1; i <= limite; i++) {
                deck.inserirAtras(i);
            }

            System.out.print("Cartas jogada fora: ");
            while (deck.total() > 1) {
                System.out.print(deck.pegarFrente());
                deck.removerFrente();

                int mover = deck.pegarFrente();
                deck.removerFrente();
                deck.inserirAtras(mover);

                if (deck.total() > 1) System.out.print(", ");
            }
            System.out.println("\nSobrou: " + deck.pegarFrente());
        }
        sc.close();
    }
}