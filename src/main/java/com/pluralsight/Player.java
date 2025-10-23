package com.pluralsight;

public class Player {
    private String name;
    private boolean isDealer;
    private Hand hand;

    public Player(String name, boolean isDealer, String hand) {
        this.name = name;
        this.isDealer = isDealer;
        this.hand = new Hand();
    }

    public String getName() {
        return name;
    }

    public boolean isDealer() {
        return isDealer;
    }

    public Hand getHand() {
        return hand;
    }

    public int getHandValue() {
        return hand.getValue();
    }

    public void dealCard(Card card) {
        hand.Deal(card);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Player{");
        sb.append("name='").append(name).append('\'');
        sb.append(", isDealer=").append(isDealer);
        sb.append(", hand=").append(hand);
        sb.append('}');
        return sb.toString();
    }
}
