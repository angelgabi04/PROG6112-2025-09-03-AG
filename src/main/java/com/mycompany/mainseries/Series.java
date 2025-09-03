/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mainseries;
import java.util.Scanner;
import java.util.ArrayList;


public class Series {
     
public String SeriesId;
public String SeriesName;
public String SeriesAge;
public String SeriesNumberOfEpisodes;
int age = 0;


// Constructor
    public Series(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        this.SeriesId = seriesId;
        this.SeriesName = seriesName;
        this.SeriesAge = seriesAge;
        this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }
    // Method to display series info
    @Override
    public String toString() {
        return "Series ID: " + SeriesId +
               ", Name: " + SeriesName +
               ", Age Restriction: " + SeriesAge +
               ", Episodes: " + SeriesNumberOfEpisodes;
    }
     // captureSeries Method 
    public static Series captureSeries(Scanner scanner){
        System.out.println("Capture a new series\n");
        System.out.println("**********************************");
        
        // Get Series ID
        System.out.println("Enter series_id:");
        String id = scanner.nextLine();
        
        // Get Series Name
        System.out.println("Enter series Name: ");
        String name = scanner.nextLine();
        
        //Get Series Age (Age Restriction implemented)
        int age =0;
        while(true){
            System.out.println("Enter Age Restriction: ");
            if(scanner.hasNextInt()){
                age = scanner.nextInt();
                scanner.nextLine();
                
                if(age >= 2 && age <= 18){
                    break;
                    
                }else {
                    System.out.println("You have entered a in correct series age !!!\nPlease re-enter the series age>>");
                    
                }
                
            }else {
                System.out.println("You have entered a in correct series age !!!\nPlease  re-enter the series age>>");
                scanner.nextLine();
                
            }
            
        }
        
        //Get Series number of episodes
            System.out.println("Enter number of episodes for: " + name);
            String episodes = scanner.nextLine();
            
           
           Series newSeries = new Series(id, name , String.valueOf(age) , episodes);

    // Display captured series before asking for menu
        System.out.println("Series processed successfully!!!\n");
        System.out.println("**********************************");
        System.out.println(newSeries);
         
         return newSeries;
                
    }
    // After SeriesIsCaptured User types(1) to go back to the menu
    public static boolean CaptureSeries(Scanner scanner, ArrayList<Series> seriesList) {
        System.out.println("Enter (1) to return to main menu or any other key to exit:");
        String choice = scanner.nextLine();
        return choice.equals("1");
    }
    // SearchSeries Method
    public static boolean SearchSeries(Scanner scanner, ArrayList<Series> seriesList){
        
        boolean found = false ;
        
        //Search by ID Ask user for Id
        System.out.println("Enter Series_id to search:\n");
        System.out.println("*************************** ");
        String search_id = scanner.nextLine();
        
        //Loop through series
        for(Series s : seriesList){
        if (s.SeriesId.equalsIgnoreCase(search_id)) {
             System.out.println("Series found");
             System.out.println("Search Series\n*****************");
             System.out.println("Series with Series id:" + "\t" + search_id );
              System.out.println(s);
              found = true;
              break;
        }
        }
         if(! found){
             System.out.println("Series with Series id:" +  "\t" + search_id + "\t" + "was not found !");
         } 
         
        // Ater search is complete User types(1) to go back to the menu
       System.out.println("Enter (1) to return to main menu or any other key to exit:");
        String choice = scanner.nextLine();
        return choice.equals("1");
     
    }
    // UpdateSeries Method
 public static boolean UpdateSeries(Scanner scanner, ArrayList<Series> seriesList){
   
     // Update using ID, Ask for ID
    System.out.print("Enter Series ID to update:\n");
    System.out.print("*************************");
    String updateId = scanner.nextLine();

    boolean found = false;
      //Loop through SeriesList to find Id
    for (Series s : seriesList) {
        if (s.SeriesId.equalsIgnoreCase(updateId)) {
            found = true;

            System.out.println("Series found: " + s);

            //  Update Series Name
            System.out.print("Enter new Series Name: ");
            s.SeriesName = scanner.nextLine();

            //  Update Age Restriction with validation 
            int age;
            while (true) {
             System.out.print("Enter new Age Restriction (2–18): ");
             if (scanner.hasNextInt()) {
              age = scanner.nextInt();
               scanner.nextLine(); // consume newline
                 if (age >= 2 && age <= 18) {
                   s.SeriesAge = String.valueOf(age);
                   break;
                    } else {
                        System.out.println("You have entered a in correct series age !!!\nPlease re-enter the series age>>");
                    
                    }
                } else {
                    System.out.println("You have entered a in correct series age !!!\nPlease re-enter the series age>>");
                    
                    scanner.nextLine(); // clear invalid input
                }
            }

            //  Update Number of Episode
            System.out.print("Enter new Number of Episodes: ");
            s.SeriesNumberOfEpisodes = scanner.nextLine();

            System.out.println("Series updated successfully!\n**************");
            System.out.println("Updated: " + s);
            break;
        }
    }

    if (!found) {
        System.out.println("Series with ID " + updateId + " not found!");
  
 }    // Ater Series is Updated User types(1) to go back to the menu
   System.out.println("Enter (1) to return to main menu or any other key to exit:");
        String choice = scanner.nextLine();
        return choice.equals("1");
    
    
}
 // DeleteSeries Method 
 public static boolean DeleteSeries(Scanner scanner, ArrayList<Series> seriesList) {
    
     // Delete BY using FOR ID
     System.out.println("DeleteSeries\n");
     System.out.println("*******************************");
    System.out.println("Enter Series ID to delete: ");
    String deleteId = scanner.nextLine();

    boolean found = false;
       // Loop through SeriesList to find Id
    for (int i = 0; i < seriesList.size(); i++) {
        Series s = seriesList.get(i);

        if (s.SeriesId.equalsIgnoreCase(deleteId)) {
            found = true;
            System.out.println("Series found: " + s);

            // Confirm deletion
            System.out.print("Are you sure you want to delete this series: " + "\t " + deleteId  +  "from the system?" +" \t" + "YES (Y)  to delete.");
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("Y")) {
                seriesList.remove(i);
                System.out.println("Series with ID " + deleteId + " was deleted successfully.");
            } else {
                System.out.println("Series was not delected.");
            }
           
            break;
        }
    }

    if (!found) {
        System.out.println("Series with ID " + deleteId + " not found!");
    }
    //  After Series is deleted User types(1) to go back to the menu
    System.out.println("Enter (1) to return to main menu or any other key to exit:");
        String choice = scanner.nextLine();
        return choice.equals("1");
    
}
 // SeriesReport Method 
 public static boolean SeriesReport(Scanner scanner, ArrayList<Series> seriesList) {
    System.out.println("Series Report - 2025\n");
    System.out.println("********************************");

    // If SeriesList IS completely empty(Nothing has been captured)
    if (seriesList.isEmpty()) {
        System.out.println("Series have not been captured yet.");
        
    } else {
        int count = 1;//Add 1 to every Serie
        //Loop through Serieslist
        for (Series s : seriesList) {
            System.out.println("Series " + count);
            System.out.println("------------------------------------");
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            System.out.println("------------------------------------");
            count++;
        }
    }

    // After Report is Displayed  User types(1) to go back to the menu
    System.out.println("\nEnter (1) to launch menu or any other key to exit:");
    String choice = scanner.nextLine();

    return choice.equals("1"); // return true if user wants menu again
}
// ExitSeriesApplication Method 
public static void ExitSeriesApplication(Scanner scanner) {
    System.out.println("ExitSeriesApplication\n");
    System.out.println("*****************************");
    System.out.println("Are you sure you want to exit the application?");
    System.out.println("Enter (Y) to exit or any other key to cancel:");
    String choice = scanner.nextLine();
    
    if (choice.equalsIgnoreCase("Y")) {
        System.out.println("Thank you for using  My Series Application. Goodbye!!!! and see you later\n************************************");
        System.exit(0); // Exit the application
    } else {
        System.out.println("Exit cancelled. Returning to main menu.");
    }
} 
 // Two Method i added
 //CountSeries();
 // ClearAllSeries();


// CountSeries Method (Asimple methd to show the total number of series in the ArrayList)
public static boolean CountSeries(Scanner scanner, ArrayList<Series> seriesList) {
    System.out.println("Series Count\n");
    System.out.println("*************************");
    
    int totalSeries = seriesList.size();
    
    if (totalSeries == 0) {
        System.out.println("There are no series in the Application.");
    } else if (totalSeries == 1) {
        System.out.println("There is 1 series in the Application.");
    } else {
        System.out.println("There are " + totalSeries + " series in the collection.");
    }
    
    //Ater CountSeries IS displayed User types(1) to go back to the menu  
    System.out.println("Enter (1) to return to main menu or any other key to exit:\n");
    String choice = scanner.nextLine();
    return choice.equals("1");
}
// ClearAllSeries Method - (Clears the entire SeriesList with confirmation)
public static boolean ClearAllSeries(Scanner scanner, ArrayList<Series> seriesList) {
    System.out.println("Clear All Series\n");
    System.out.println("**********************");
    
    if (seriesList.isEmpty()) {
        System.out.println("The seriesArrayList is already empty.");
    } else {
        System.out.println("This will delete ALL " + seriesList.size() + " series!");
        System.out.print("Are you sure you want to delete? Enter 'DELETE' to confirm: ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("DELETE")) {
            seriesList.clear();
            System.out.println("All series have been deleted successfully.\n*******************");
        } else {
            System.out.println("Clear operation cancelled.");
        }
    }
    
    //Ater Series are cleared User types(1) to go back to the menu 
    System.out.println("Enter (1) to return to main menu or any other key to exit:\n");
    String choice = scanner.nextLine();
    return choice.equals("1");
}
 


 
}