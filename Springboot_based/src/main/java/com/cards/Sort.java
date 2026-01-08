package com.cards;


import java.util.*;

public class Sort {
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();

        List<Card> drawnCards = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            drawnCards.add(deck.drawCard());
        }

        drawnCards.sort(
                Comparator.comparingInt((Card c) -> c.getSuit().getValue())
                        .thenComparingInt(c -> c.getRank().getValue())
        );

        drawnCards.forEach(System.out::println);
    }
}

