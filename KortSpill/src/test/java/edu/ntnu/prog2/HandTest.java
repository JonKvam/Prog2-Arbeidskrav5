package edu.ntnu.prog2;

import edu.ntnu.prog2.prog2.Card;
import edu.ntnu.prog2.prog2.Hand;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;


public class HandTest {


  private Card queen = new Card('S',12);
  private Card heart5 = new Card('H',5);
  private Card heart3 = new Card('H', 3);
  private Card heart2 = new Card('H',2);
  private Card heart8 = new Card('H', 8);
  private Card heart11 = new Card('H', 11);

  @Test
  public void testIsFlush() {
    Hand flushHand = new Hand(List.of(heart11, heart2, heart3, heart8, heart5));
    assertEquals(true, flushHand.isFlush());
  }

  @Test
  public void testIsNotFlush() {
    Hand flushHand = new Hand(List.of(heart11, heart2, heart3, heart8, queen));
    assertEquals(false, flushHand.isFlush());
  }

  @Test
  public void testSumHand() {
    Hand sumHand = new Hand(List.of(heart11, heart2, heart3, heart8, heart5));
    assertEquals(29, sumHand.sumHand());
  }

  @Test
  public void testQueen() {
    Hand queenHand = new Hand(List.of(heart11, heart2, heart3, heart8, queen));
    assertEquals(true, queenHand.containsQueenOfSpades());
  }

  @Test
  public void testNoQueen() {
    Hand noQueenHand = new Hand(List.of(heart11, heart2, heart3, heart8, heart5));
    assertEquals(false, noQueenHand.containsQueenOfSpades());
  }

  @Test
  public void heartHand() {
    Hand heartHand = new Hand(List.of(heart11, heart2, queen));
    assertEquals("H11 H2", heartHand.showHearts());
  }
}
