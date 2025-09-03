/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainseries.MathQuizGame;



public class player {
    //"RegularPlayer" in the game 
    
   private String name;
    private int highScore;
    
    //Constructor for player
    public player(String name) {
        this.name = name;
        this.highScore = 0;
    }
    
    public String getName() {
        return name;
    }
    
    public int getHighScore() {
        return highScore;
    }
    
    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }
    
    public int applyBonus(int score) {
        return score; // "RegularPlayer"  get no bonus
    }
    
    public String getPlayerType() {
        return "RegularPlayer";
    }
} 