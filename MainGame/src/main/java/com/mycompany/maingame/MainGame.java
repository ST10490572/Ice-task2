/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.maingame;

/**
 *
 * @author PC
 */
public class MainGame {

    public static void main(String[] args) {
        Dragon dragon = new Dragon("Shrek", 120, 20, 15);
        Phoenix phoenix = new Phoenix("Sonic", 80, 18);

        System.out.println("=== Creature Details ===");
        dragon.displayInfo();
        System.out.println();
        phoenix.displayInfo();
        System.out.println("========================\n");

        System.out.println("The battle begins!\n");

        // Dragon roars
        dragon.roar();

        // Round 1
        dragon.attack(phoenix);
        phoenix.attack(dragon);

        // Round 2
        dragon.attack(phoenix);
        phoenix.attack(dragon);

        // Round 3
        dragon.attack(phoenix); // Might trigger revive
        phoenix.attack(dragon);

        System.out.println("\n=== Final Stats ===");
        dragon.displayInfo();
        System.out.println();
        phoenix.displayInfo();
    }
}
