/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainseries;

import java.util.Scanner;
import java.util.ArrayList;

public class MainSeries {
    public static void main(String[] args) {
        
        // Implement  an array list 
        ArrayList<Series> seriesList = new ArrayList<>();
        //Scanner object
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        boolean continueRunning = true;
        
        
        // when Application starts:The following method is displayed
        System.out.println("******************************");
        System.out.println("LATEST SERIES - 2025");
        System.out.println("******************************");
        System.out.println("Enter (1) to launch menu or any other key to exit ");
        System.out.println("******************************");
        // Take initial choice from user
        String startChoice = scanner.nextLine();  

        if (startChoice.equals("1")) {
            System.out.println("Please select one of the following menu items:");
           
            // While loop with a condition = Running
            while (running) { 

            // Array for Menu items
            String[] MenuScreen = {
                "(1) Capture a new series.",
                "(2) Search for a series.",
                "(3) Update series age restriction.",
                "(4) Delete a series.",
                "(5) Print series report - 2025",
                "(6) Exit Application.",
                "(7) Count Series.",
                "(8) Clear All Series. "
            };

            // loop through menu items
            for (int i = 0; i < MenuScreen.length; i++) {
                System.out.println(MenuScreen[i]);
            }

            // Ask user for menu option
            System.out.print("Enter your choice: ");
            int menuChoice = scanner.nextInt();
            scanner.nextLine();

      // Handling user input
            switch (menuChoice) {
    case 1:
    System.out.println("How many series do you want to capture?: ");
     int count = scanner.nextInt();
     scanner.nextLine();
     //Loop through the number of series captured
     for(int i = 0;i< count ; i++){
     Series newSeries = Series.captureSeries(scanner);
     seriesList.add(newSeries); 
         }
                        
      System.out.println("Series processed successfully!!!\n");
      // Returns to MenuChoic
    boolean goMenu1 = Series.CaptureSeries(scanner, seriesList);
     if (!goMenu1) {
       System.out.println("Exiting application... Goodbye!");
     System.exit(0);
        }          
           break;
           
    case 2:
     System.out.println("You selected: Search for a series.");
      Series.SearchSeries(scanner, seriesList);
       //  Returns to MenuChoic           
     boolean goMenu2 = Series.SearchSeries(scanner, seriesList);
    if (!goMenu2) {
     System.out.println("Exiting application... Goodbye!");
     System.exit(0);
        }
           break;
           
    case 3:
    System.out.println("You selected: Update series age restriction.");
    Series.UpdateSeries(scanner, seriesList);
     //  Returns to MenuChoic       
    boolean goMenu3 = Series.UpdateSeries(scanner, seriesList);
     if (!goMenu3) {
     System.out.println("Exiting application... Goodbye!");
     System.exit(0);
            }
            break;
            
    case 4:
    System.out.println("You selected: Delete a series.");
    Series.DeleteSeries(scanner, seriesList);
     //  Returns to MenuChoic         
    boolean goMenu4 = Series.DeleteSeries(scanner, seriesList);
    if (!goMenu4) {
     System.out.println("Exiting application... Goodbye!");
     System.exit(0);
           }
           break;
           
    case 5:
    System.out.println("You selected: Print series report - 2025");
                    
    boolean goMenu5 = Series.SeriesReport(scanner, seriesList);
    if (!goMenu5) {
     System.out.println("Exiting application... Goodbye!");
     System.exit(0);
            }
                break;
                    
    case 6:
    System.out.println("Exiting Application...");
    //Implement ExistApplication Method
     Series.ExitSeriesApplication(scanner);
     System.out.println("Exiting application... Goodbye!");
     System.exit(0);
            break;
            
    case 7:
    continueRunning = Series.CountSeries(scanner, seriesList);
    boolean goMenu7 = Series.CountSeries(scanner, seriesList);
    if (!goMenu7) { 
     System.out.println("Exiting application... Goodbye!");
     System.exit(0);
    }
    break;
    
    case 8:
      continueRunning = Series.ClearAllSeries(scanner, seriesList);
      boolean goMenu8 = Series.ClearAllSeries(scanner, seriesList);
    if (!goMenu8) {
     System.out.println("Exiting application... Goodbye!");
     System.exit(0);
    }
    break;  
            
           //Default option incase the user does not cjoice any of the options above
               default:
                    System.out.println("choice not available!!!, please try again.");
            }
            }
        } else {
            System.out.println("Application exited.");
            
        }
        
       
        scanner.close();
    }
}