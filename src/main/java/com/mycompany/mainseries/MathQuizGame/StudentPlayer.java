/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainseries.MathQuizGame;


public class StudentPlayer extends player{
    
    //Constructor StudentPlayer
  public StudentPlayer(String name) {
        super(name);
    }
     // override applyBonus as this playerType gets +1 bonus
    @Override
    public int applyBonus(int score) {
        return score + 1; // Student players get 1 bonus point
    }
    
    @Override
    public String getPlayerType() {
        return "StudentPlayer";
    }
}  
