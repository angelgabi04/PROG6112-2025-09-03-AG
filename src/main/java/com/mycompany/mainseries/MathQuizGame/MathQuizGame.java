/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.mainseries.MathQuizGame;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// MATH QUIZ GAME
// A multiple-choice math question game
// Took some inspiration and features from the Series PROJECT
//  Features:
//  Three player types with inheritance hierarchy:
//  1. Regular Player (base class)
//  2. Student Player (gets +1 bonus point)
//  3. Advanced Player (gets +2 bonus points)
//   ChatGPT Reference: Some of some codes were developed 

public class MathQuizGame {
   // ArrayList of players
    private static ArrayList<player> players = new ArrayList<>();
    //scanner OBj
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        //Display Welcome message
        System.out.println("***********************************");
        System.out.println(" Welcome to the Math Quiz Game! ");
        System.out.println("***********************************");
        
        //Menu items with a while loop to loop through the menu items 
        boolean exit = false;
        while (!exit) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Play Game");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Exit");
            System.out.print("Choose an option (1-3): ");
            
            // Get choice from users for menu
            int choice = getIntInput(1, 3);
            
            switch (choice) {
                case 1:
                    playGame();
                    break;
                case 2:
                    displayLeaderboard();
                    break;
                case 3:
                    exit = true;
                    System.out.println("Thank you for playing the MathQuizGame!!!");
                    break;
            }
        }
        scanner.close();
    }
       // Method  
    private static void playGame() {
        System.out.print("Enter your name Please: ");
        String playerName = scanner.nextLine();
        
        // Check if player already exists
        // AI generated 
        player currentPlayer = null;
        for (player p : players) {
            if (p.getName().equalsIgnoreCase(playerName)) {
                currentPlayer = p;
                break;
            }
        }
        
        // If A  player doesn't exist, create a new one
        if (currentPlayer == null) {
            System.out.println("Select player type:");
            System.out.println("1. Regular Player");
            System.out.println("2. Student Player (gets 1 bonus point)");
            System.out.println("3. Advanced Player (gets 2 bonus points)");
            System.out.print("Choose player type (1-3): ");
            
            // Get choice from user for playerType
            int playerType = getIntInput(1, 3);
            
            switch (playerType) {
                case 1:
                    currentPlayer = new player(playerName);
                    break;
                case 2:
                    currentPlayer = new StudentPlayer(playerName);
                    break;
                case 3:
                    currentPlayer = new AdvancedPlayer(playerName);
                    break;
            }
           // Add to currentPlayer
            players.add(currentPlayer);
        }
        
        // Start the quiz
        int score = runQuiz(currentPlayer);
        
        // Update player's high score if needed
        if (score > currentPlayer.getHighScore()) {
            currentPlayer.setHighScore(score);
        }
        
        // Display results
        System.out.println("*********QUIZ COMPLETE************");
         System.out.println("*********Congradulations**********");
        System.out.println("Player: " + currentPlayer.getName());
        System.out.println("Final Score: " + score + "/10");
        System.out.println("High Score: " + currentPlayer.getHighScore() + "/10");
        System.out.println("Player Type: " + currentPlayer.getPlayerType());
    }
    
    private static int runQuiz(player player) {
        int score = 0;
        
        //Array for questions 
        String[] questions = {
            "7 + 3 = ?", 
            "4 * 6 = ?", 
            "9 + 2 = ?", 
            "5 * 8 = ?", 
            "1 + 10 = ?",
            "3 * 7 = ?",
            "6 + 4 = ?", 
            "2 * 9 = ?", 
            "8 + 5 = ?", 
            "10 * 10 = ?"
        };
        //Array for the correctAnswers
        int[] correctAnswers = {10, 24, 11, 40, 11, 21, 10, 18, 13, 100};
        
        // 2D Array for options 5 Options in Total
        int[][] options = {
            {10, 12, 8, 14, 9},
            {24, 20, 18, 30, 28},
            {11, 10, 13, 15, 9},
            {40, 35, 45, 30, 50},
            {11, 12, 9, 14, 15},
            {21, 18, 24, 27, 20},
            {10, 12, 14, 8, 16},
            {18, 20, 16, 22, 24},
            {13, 12, 14, 15, 10},
            {100, 90, 110, 120, 80}
        };
         
        // Loop through questions 
        // AI generated 
        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQ" + (i + 1) + ": " + questions[i]);
            for (int j = 0; j < options[i].length; j++) {
                System.out.println((j + 1) + ") " + options[i][j]);
            }
            System.out.print("Choose option (1-5): ");
            int choice = getIntInput(1, 5);
            
            if (options[i][choice - 1] == correctAnswers[i]) {
                System.out.println("Fantastic! Your Answer is Correct!\n");
                score++;
            } else {
                System.out.println("Unfortunately Your Answer is Wrong.");
                System.out.println("Correct answer is: " + correctAnswers[i] + "\n");
            }
        }
        
        // Apply bonus points based on player type
        score = player.applyBonus(score);
        
        return score;
    }
    
    private static void displayLeaderboard() {
        if (players.isEmpty()) {
            System.out.println("No players yet. Play a game first!");
            return;
        }
        
        // Sort players by high score (descending order)
        // AI generated 
        Collections.sort(players, new Comparator<player>() {
            @Override
            public int compare(player p1, player p2) {
                return Integer.compare(p2.getHighScore(), p1.getHighScore());
            }
        });
        
        System.out.println("\n=== LEADERBOARD ===");
        System.out.println("Rank\tName\t\tType\t\tHigh Score");
        System.out.println("------------------------------------------------");
        
        for (int i = 0; i < players.size(); i++) {
            player p = players.get(i);
            System.out.println((i + 1) + "\t" + p.getName() + "\t\t" + 
                              p.getPlayerType() + "\t\t" + p.getHighScore() + "/10");
        }
    }
     // Method  continuously prompts the user to enters a vaild integer
     // Uses try-catch to handle non-numeric inputs
     //AI generated 
    private static int getIntInput(int min, int max) {
        int input = -1;
        while (input < min || input > max) {
            try {
                input = Integer.parseInt(scanner.nextLine());
                if (input < min || input > max) {
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
        return input;
    }
}