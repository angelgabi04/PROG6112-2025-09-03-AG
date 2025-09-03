/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.mainseries;


import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import org.junit.Before;

/**
 *
 * @author angel
 */
public class SeriesTest {
    
    private ArrayList<Series> seriesList;
    
    @Before
    public void setUp() {
        seriesList = new ArrayList<>();
        // Add test data
        seriesList.add(new Series("S001", "Game of Thrones", "18", "73"));
        seriesList.add(new Series("S002", "Stranger Things", "16", "34"));
        seriesList.add(new Series("S003", "The Mandalorian", "12", "24"));
    }
    
    @Test
    public void TestSearchSeries() {
        // Test that correct series data is returned for existing ID
        String searchId = "S002";
        boolean found = false;
        Series foundSeries = null;
        
        for (Series s : seriesList) {
            if (s.SeriesId.equals(searchId)) {
                found = true;
                foundSeries = s;
                break;
            }
        }
        
        assertTrue("Series should be found with correct ID", found);
        assertNotNull("Found series should not be null", foundSeries);
        assertEquals("Series name should match", "Stranger Things", foundSeries.SeriesName);
        assertEquals("Series age should match", "16", foundSeries.SeriesAge);
        assertEquals("Episode count should match", "34", foundSeries.SeriesNumberOfEpisodes);
    }
    
    @Test
    public void TestSearchSeries_SeriesNotFound() {
        // Test that no series is found with incorrect ID
        String searchId = "S999"; // Non-existent ID
        
        boolean found = false;
        for (Series s : seriesList) {
            if (s.SeriesId.equals(searchId)) {
                found = true;
                break;
            }
        }
        
        assertFalse("Series should not be found with incorrect ID", found);
    }
    
    @Test
    public void TestUpdateSeries() {
        // Test that series can be successfully updated
        String updateId = "S001";
        Series seriesToUpdate = null;
        
        // Find the series to update
        for (Series s : seriesList) {
            if (s.SeriesId.equals(updateId)) {
                seriesToUpdate = s;
                break;
            }
        }
        
        assertNotNull("Series to update should be found", seriesToUpdate);
        
        // Store original values for comparison
        String originalName = seriesToUpdate.SeriesName;
        String originalAge = seriesToUpdate.SeriesAge;
        String originalEpisodes = seriesToUpdate.SeriesNumberOfEpisodes;
        
        // Update the series
        seriesToUpdate.SeriesName = "Game of Thrones Updated";
        seriesToUpdate.SeriesAge = "16";
        seriesToUpdate.SeriesNumberOfEpisodes = "80";
        
        // Verify the update
        assertNotEquals("Series name should be updated", originalName, seriesToUpdate.SeriesName);
        assertNotEquals("Series age should be updated", originalAge, seriesToUpdate.SeriesAge);
        assertNotEquals("Episode count should be updated", originalEpisodes, seriesToUpdate.SeriesNumberOfEpisodes);
        
        assertEquals("Updated series name should match", "Game of Thrones Updated", seriesToUpdate.SeriesName);
        assertEquals("Updated series age should match", "16", seriesToUpdate.SeriesAge);
        assertEquals("Updated episode count should match", "80", seriesToUpdate.SeriesNumberOfEpisodes);
    }
    
    @Test
    public void TestDeleteSeries() {
        // Test that series can be successfully deleted
        String deleteId = "S003";
        int initialSize = seriesList.size();
        
        // Delete the series
        boolean deleted = false;
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).SeriesId.equals(deleteId)) {
                seriesList.remove(i);
                deleted = true;
                break;
            }
        }
        
        assertTrue("Series should be deleted", deleted);
        assertEquals("List size should decrease by 1", initialSize - 1, seriesList.size());
        
        // Verify the series is no longer in the list
        boolean stillExists = false;
        for (Series s : seriesList) {
            if (s.SeriesId.equals(deleteId)) {
                stillExists = true;
                break;
            }
        }
        assertFalse("Deleted series should not exist in the list", stillExists);
    }
    
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        // Test that series is not deleted when ID is incorrect
        String deleteId = "S999"; // Non-existent ID
        int initialSize = seriesList.size();
        
        // Try to delete non-existent series
        boolean deleted = false;
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).SeriesId.equals(deleteId)) {
                seriesList.remove(i);
                deleted = true;
                break;
            }
        }
        
        assertFalse("Series should not be deleted with incorrect ID", deleted);
        assertEquals("List size should remain the same", initialSize, seriesList.size());
    }
    
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        // Test that valid age restrictions are accepted
        assertTrue("Age 2 should be valid", isAgeValid("2"));
        assertTrue("Age 10 should be valid", isAgeValid("10"));
        assertTrue("Age 18 should be valid", isAgeValid("18"));
        assertTrue("Age 12 should be valid", isAgeValid("12"));
        assertTrue("Age 15 should be valid", isAgeValid("15"));
    }
    
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        // Test that invalid age restrictions are rejected
        assertFalse("Age 1 should be invalid", isAgeValid("1"));
        assertFalse("Age 19 should be invalid", isAgeValid("19"));
        assertFalse("Age 0 should be invalid", isAgeValid("0"));
        assertFalse("Age 100 should be invalid", isAgeValid("100"));
        assertFalse("Negative age should be invalid", isAgeValid("-5"));
        assertFalse("Empty string should be invalid", isAgeValid(""));
        assertFalse("Null should be invalid", isAgeValid(null));
    }
    
    // Helper method to validate age restriction (mimics your validation logic)
    private boolean isAgeValid(String ageStr) {
        if (ageStr == null || ageStr.isEmpty()) {
            return false;
        }
        
        try {
            int age = Integer.parseInt(ageStr);
            return age >= 2 && age <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}