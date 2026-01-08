package com.cards;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DemoApplicationTests {

	@Test
    void newDeckHas52Cards() {
        Deck deck = new Deck();
        assertEquals(52, deck.size(), "Deck should initialize with 52 cards");
    }


    @Test
    void drawingAllCardsProducesUniqueSet() {
        Deck deck = new Deck();
        deck.shuffle();
        Set<Card> seen = new HashSet<>();
        for (int i = 0; i < 52; i++) {
            Card c = deck.drawCard();
            assertTrue(seen.add(c), "Duplicate card detected: " + c);
        }
        assertEquals(52, seen.size(), "Should have 52 unique cards");
        assertThrows(NoSuchElementException.class, deck::drawCard, "Drawing past empty deck should throw");
    }


    @Test
    void customComparatorSortsBySuitThenRank() {
        List<Card> cards = Arrays.asList(
                new Card(Suit.HEARTS, Rank.KING),
                new Card(Suit.HEARTS, Rank.TWO),
                new Card(Suit.SPADES, Rank.ACE)
        );

        cards.sort(
                Comparator.comparingInt((Card c) -> c.getSuit().getValue())
                        .thenComparingInt(c -> c.getRank().getValue())
        );
        assertEquals(Rank.TWO, cards.get(0).getRank());
        assertEquals(Rank.KING, cards.get(1).getRank());
        assertEquals(Suit.SPADES, cards.get(2).getSuit());
        assertEquals(Rank.ACE, cards.get(2).getRank());
    }





}
