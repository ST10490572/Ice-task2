/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.maingame;

/**
 *
 * @author PC
 */
public class Dragon extends Creature {

    private int firePower;

    public Dragon(String name, int health, int attackPower, int firePower) {
        super(name, health, attackPower);
        this.firePower = firePower;
    }

    @Override
    public void attack(Creature target) {
        int totalDamage = attackPower + firePower;
        System.out.println(name + " breathes fire at " + target.name + " for " + totalDamage + " damage!");
        target.takeDamage(totalDamage);
    }

    public void roar() {
        System.out.println(name + " lets out a thunderous roar! 🔥🐉🔥");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Fire Power: " + firePower);
    }
}
