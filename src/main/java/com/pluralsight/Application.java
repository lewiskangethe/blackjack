package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;


public class Application {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Deck deck = new Deck();
        Hand hand1 = new Hand();

        System.out.println("Please enter the number of players: ");
        int numberOfPlayers = scanner.nextInt();
        scanner.nextLine();

        ArrayList<Player> players = new ArrayList<>();

//        for (int i = 1; i <=numberOfPlayers; i++){
//            System.out.println("Enter player name " + i + ": ");
//            String name = scanner.nextLine();
//            players.add(new Player(name, false, "hand1"));
//        }

        ArrayList<Hand> hands = new ArrayList<>();

        for (int i = 0; i < numberOfPlayers; i++) {
//            Hand hand1 = new Hand();
        }
// deal 5 cards
        for (int j = 0; j < 5; j++) {
// get a card from the deck
            Card card = deck.deal();
// deal that card to the hand
//
            if (card != null) card.flip();
            hands.add(hand1);
        }
        hands.add(hand1);

        int handValue = hand1.getValue();
        System.out.println("This hand is worth " + handValue);
    }
}

