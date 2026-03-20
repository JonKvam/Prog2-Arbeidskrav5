package edu.ntnu.prog2.prog2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DeckOfCards {

  private final char[] suits = {'S', 'H', 'D', 'C'};
  private final List<Card> cards;

  public DeckOfCards() {
    this.cards =new ArrayList<>();

    for (char suit: suits) {
      for (int value = 1; value <= 13; value++) {
        cards.add(new Card(suit, value));
      }
    }
  }

  public List<Card> getCards() {
    return cards;
  }

  public Hand dealHand(int n) {
    List<Card> tempDeck = new ArrayList<>(cards); // kopi
    List<Card> handCards = new ArrayList<>();
    Random random = new Random();

    for (int i = 0; i < n; i++) {
      int index = random.nextInt(tempDeck.size());
      handCards.add(tempDeck.remove(index));
    }

    return new Hand(handCards);
  }


}
