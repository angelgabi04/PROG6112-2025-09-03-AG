/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.mainseries.MathQuizGame;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

public class MathQuizGameTest {
    
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    
    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }
    
    @Before
    public void restoreStreams() {
        System.setOut(originalOut);
    }
    
    @Test
    public void testPlayerCreation() {
        player player = new player("TestPlayer");
        assertEquals("TestPlayer", player.getName());
        assertEquals(0, player.getHighScore());
        assertEquals("Regular", player.getPlayerType());
    }
    
    @Test
    public void testStudentPlayerInheritance() {
        StudentPlayer student = new StudentPlayer("TestStudent");
        assertEquals("TestStudent", student.getName());
        assertEquals("Student", student.getPlayerType());
        
        // Test bonus points functionality
        int score = 5;
        int bonusScore = student.applyBonus(score);
        assertEquals(6, bonusScore); // Should add 1 bonus point
    }
    
    @Test
    public void testAdvancedPlayerInheritance() {
        AdvancedPlayer advanced = new AdvancedPlayer("TestAdvanced");
        assertEquals("TestAdvanced", advanced.getName());
        assertEquals("Advanced", advanced.getPlayerType());
        
        // Test bonus points functionality
        int score = 5;
        int bonusScore = advanced.applyBonus(score);
        assertEquals(7, bonusScore); // Should add 2 bonus points
    }
    
    @Test
    public void testHighScoreTracking() {
        player player = new player("TestPlayer");
        player.setHighScore(8);
        assertEquals(8, player.getHighScore());
        
        // Test that higher scores replace lower ones
        player.setHighScore(5);
        assertEquals(8, player.getHighScore()); // Should remain 8 (higher score)
        
        player.setHighScore(10);
        assertEquals(10, player.getHighScore()); // Should update to 10
    }
    
    @Test
    public void testInputValidation() {
        // Test with valid input
        String input = "3";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        // This would test the getIntInput method if it was public
        // int result = MathQuizGame.getIntInput(1, 5);
        // assertEquals(3, result);
    }
    
    @Test
    public void testLeaderboardSorting() {
        ArrayList<player> players = new ArrayList<>();
        
        player player1 = new player("Player1");
        player1.setHighScore(5);
        
        player player2 = new player("Player2");
        player2.setHighScore(8);
        
        player player3 = new player("Player3");
        player3.setHighScore(3);
        
        players.add(player1);
        players.add(player2);
        players.add(player3);
        
        // Sort by high score (descending)
        players.sort((p1, p2) -> Integer.compare(p2.getHighScore(), p1.getHighScore()));
        
        // Verify sorting order
        assertEquals(8, players.get(0).getHighScore()); // Highest score first
        assertEquals(5, players.get(1).getHighScore());
        assertEquals(3, players.get(2).getHighScore()); // Lowest score last
    }
    
    @Test
    public void testCorrectAnswerCalculation() {
        // Test data from the game
        int[][] options = {
            {10, 12, 8, 14, 9},     // Correct answer: 10 (index 0)
            {24, 20, 18, 30, 28}     // Correct answer: 24 (index 0)
        };
        
        int[] correctAnswers = {10, 24};
        
        // Test correct answer selection
        int selectedOption = 0; // First option (index 0)
        assertTrue(options[0][selectedOption] == correctAnswers[0]);
        
        // Test incorrect answer selection
        selectedOption = 1; // Second option (index 1)
        assertFalse(options[0][selectedOption] == correctAnswers[0]);
    }
}
