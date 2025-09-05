/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.maingame;

/**
 *
 * @author PC
 */
public class Phoenix extends Creature {

    private boolean hasRevived;

    public Phoenix(String name, int health, int attackPower) {
        super(name, health, attackPower);
        this.hasRevived = false;
    }

    @Override
    public void takeDamage(int amount) {
        health -= amount;
        if (health <= 0) {
            if (!hasRevived) {
                hasRevived = true;
                health = 50; // revive with some health
                System.out.println(name + " has been defeated... but rises again from the ashes with 50 health! 🔥🦅🔥");
            } else {
                health = 0;
                System.out.println(name + " has been defeated and cannot revive again!");
            }
        } else {
            System.out.println(name + " now has " + health + " health left.");
        }
    }
}
