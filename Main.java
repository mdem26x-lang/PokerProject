package com.victor.pokerproject;

public class Main {
    public static void main(String[] args) {
        Deck miDeck = new Deck();
        
        System.out.println("--- PRUEBA DE MÉTODOS DEL DECK --- \n");
        
        miDeck.shuffle();
        System.out.println();
        
        System.out.println("-> Ejecutando head():");
        miDeck.head();
        System.out.println();
        
        System.out.println("-> Ejecutando pick():");
        miDeck.pick();
        System.out.println();
        
        System.out.println("-> Ejecutando hand():");
        miDeck.hand();
        System.out.println();
    }
}