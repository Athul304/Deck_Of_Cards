package com.cards;

import java.util.*;

public class Deck {
    private final Deque<Card> cards = new ArrayDeque<>(52); // top = front

    public Deck() {
        List<Card> all = new ArrayList<>(52);
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                all.add(new Card(suit, rank));
            }
        }
        // load into deque with "top" at the front (index 0)
        all.forEach(cards::addLast);
    }

    public void shuffle() {
        List<Card> temp = new ArrayList<>(cards);
        Collections.shuffle(temp);
        cards.clear();
        temp.forEach(cards::addLast);
    }

    public Card drawCard() {
        Card c = cards.pollFirst(); // removes head or returns null
        if (c == null) {
            throw new NoSuchElementException("The deck is empty");
        }
        return c;
    }

    public int size() {
        return cards.size();
    }
}
