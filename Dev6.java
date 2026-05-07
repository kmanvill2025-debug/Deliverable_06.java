import java.util.ArrayList;
import java.util.Collections;

class Card
{
    private String suit;
    private String rank;

    public Card(String suit, String rank)
    {
        this.suit = suit;
        this.rank = rank;
    }

    public String toString()
    {
        return rank + " of " + suit;
    }
}

class Deck
{
    private ArrayList<Card> cards;

    public Deck()
    {
        cards = new ArrayList<Card>();
    }

    // Create full 52-card deck
    public void createDeck()
    {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        String[] ranks = {
            "Ace", "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "Jack", "Queen", "King"
        };

        for (String suit : suits)
        {
            for (String rank : ranks)
            {
                cards.add(new Card(suit, rank));
            }
        }
    }

    // Shuffle deck
    public void shuffleDeck()
    {
        Collections.shuffle(cards);
    }

    public ArrayList<Card> getCards()
    {
        return cards;
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Deck deck = new Deck();

        // Build deck
        deck.createDeck();

        // OPTIONAL: show original order (comment out if not needed)
        System.out.println("=== ORIGINAL DECK ===");
        for (Card c : deck.getCards())
        {
            System.out.println(c);
        }

        // Shuffle deck
        deck.shuffleDeck();

        // Show shuffled deck
        System.out.println("\n=== SHUFFLED DECK ===");
        for (Card c : deck.getCards())
        {
            System.out.println(c);
        }
    }
}
