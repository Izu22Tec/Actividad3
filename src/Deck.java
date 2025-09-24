import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    private List<Card> cards;   // Lista con las 52 cartas

    public Deck() {
        cards = new ArrayList<>();
        String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
        String[] colores = {"Negro", "Rojo"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q", "K"};

        for (String palo : palos) {
            String color = (palo.equals("Corazones") || palo.equals("Diamantes")) ? colores[1] : colores[0];
            for (String valor : valores) {
                cards.add(new Card(palo, color, valor));
            }
        }
    }

    // Mezclar el deck
    public void shuffle() {
        Collections.shuffle(cards);
        System.out.println("Se mezcló el Deck.");
    }

    // Mostrar la primera carta y removerla
    public void head() {
        if (!cards.isEmpty()) {
            Card primera = cards.remove(0);
            System.out.println(primera);
            System.out.println("Quedan " + cards.size() + " cartas en deck");
        }
    }

    // Seleccionar una carta al azar y removerla
    public void pick() {
        if (!cards.isEmpty()) {
            Random rand = new Random();
            int index = rand.nextInt(cards.size());
            Card seleccionada = cards.remove(index);
            System.out.println(seleccionada);
            System.out.println("Quedan " + cards.size() + " cartas en deck");
        }
    }

    // Regresar 5 cartas y removerlas
    public void hand() {
        if (cards.size() >= 5) {
            for (int i = 0; i < 5; i++) {
                Card carta = cards.remove(0);
                System.out.println(carta);
            }
            System.out.println("Quedan " + cards.size() + " cartas en deck");
        } else {
            System.out.println("No hay suficientes cartas para repartir una mano.");
        }
    }

    // Metodo main de prueba
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();
        deck.head();
        deck.pick();
        deck.hand();
    }
}
