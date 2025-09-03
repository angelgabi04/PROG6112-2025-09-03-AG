/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainseries.MathQuizGame;

/**
 *
 * @author angel
 */
public class AdvancedPlayer extends player {
    
    //Constructor AdvancedPlayer
public AdvancedPlayer(String name) {
        super(name);
    }
    
      // override applyBonus as this playerType gets +2 bonus
    @Override
    public int applyBonus(int score) {
        return score + 2; // Advanced players get 2 bonus points
    }
    
    @Override
    public String getPlayerType() {
        return "AdvancedPlayer";
    }
}
