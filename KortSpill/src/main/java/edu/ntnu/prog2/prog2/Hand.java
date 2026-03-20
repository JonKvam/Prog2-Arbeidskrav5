package edu.ntnu.prog2.prog2;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class Hand {

  private List<Card> cards;

  public Hand(List<Card> cards) {
    this.cards = cards;
  }

  public List<Card> getCards() {
    return cards;
  }

  public boolean isFlush() {
    char suit = cards.get(0).getSuit();
    return cards.stream().allMatch(card -> card.getSuit() == suit);
  }

  public String showHearts() {
    String hearts = cards.stream()
                    .filter(card -> card.getSuit() == 'H')
                    .map(Card::toString)
                    .collect(Collectors.joining(" "));

    if (hearts.isEmpty()) {
      return "No hearts this hand";
    }
      return hearts;
  }

  public boolean containsQueenOfSpades() {
    return cards.stream()
          .anyMatch(card -> card.getSuit() == 'S' && card.getValue() == 12);

  }

  public int sumHand() {
    return cards.stream()
            .mapToInt(Card::getValue).sum();
  }
}
