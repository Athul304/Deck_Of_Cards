package com.cards;



public enum Suit {
    HEARTS(1), DIAMONDS(2), CLUBS(3), SPADES(4);

    private final int value;

    private Suit(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public boolean isRed() {
        return this == HEARTS || this == DIAMONDS;
    }

    public boolean isBlack() {
        return this == CLUBS || this == SPADES;
    }


    @Override
    public String toString() {
        // user-friendly display
        return name().substring(0, 1) + name().substring(1).toLowerCase();
    }



}
