package lab_7;

import java.io.*;
import java.util.*;

public class lab_7 {
    public static void main(String[] args) {
        ArrayList<String> countries = new ArrayList<String>(24);
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
            String s1 = null;
            String s2 = null;
            int punkt;

            System.out.println("Catalog: Country — Capital");

            // Initial population of the dynamic array (10 countries and their capitals)
            countries.add("Ukraine");
            countries.add("Kyiv");
            countries.add("Poland");
            countries.add("Warsaw");
            countries.add("Germany");
            countries.add("Berlin");
            countries.add("France");
            countries.add("Paris");
            countries.add("Italy");
            countries.add("Rome");
            countries.add("Spain");
            countries.add("Madrid");
            countries.add("United Kingdom");
            countries.add("London");
            countries.add("Czechia");
            countries.add("Prague");
            countries.add("Austria");
            countries.add("Vienna");
            countries.add("Japan");
            countries.add("Tokyo");

            // Check if the list is not empty and display the number of records
            if (!countries.isEmpty()) {
                System.out.println("Number of countries in the list = " + countries.size() / 2);
            }

            System.out.println("\n0 - Exit the program");
            System.out.println("1 - Search for a capital by country name");
            System.out.println("2 - Add a new country to the list");
            System.out.println("3 - Remove a country from the list");
            System.out.println("4 - Display the entire list");
            System.out.println("Enter the mode number:");
            s2 = br.readLine();

            do {
                punkt = Integer.parseInt(s2);
                switch (punkt) {
                    // Search for a country
                    case 1:
                        System.out.println("Enter the country name to search:");
                        s1 = br.readLine();
                        if (countries.contains(s1)) {
                            int j = countries.indexOf(s1);
                            if (j % 2 == 0) {
                                System.out.println(s1 + " — " + countries.get(j + 1));
                            } else {
                                System.out.println("Sorry, that country is not found (you entered a capital).");
                            }
                        } else {
                            System.out.println("Sorry, that country is not in the list.");
                        }
                        System.out.println("Enter the mode number:");
                        s2 = br.readLine();
                        break;

                    // Add a new country
                    case 2:
                        System.out.println("Enter the country name:");
                        s1 = br.readLine();
                        countries.add(s1);
                        System.out.println("Enter the capital city:");
                        s1 = br.readLine();
                        countries.add(s1);
                        System.out.println("Record added successfully.");
                        System.out.println("Enter the mode number:");
                        s2 = br.readLine();
                        break;

                    // Remove a country
                    case 3:
                        System.out.println("Enter the country name to remove:");
                        s1 = br.readLine();
                        if (countries.contains(s1)) {
                            int j = countries.indexOf(s1);
                            if (j % 2 == 0) {
                                System.out.println(s1 + " — " + countries.get(j + 1) + " has been removed from the list.");
                                countries.remove(j);
                                countries.remove(j); // after removing the country, the capital shifts to index j
                            } else {
                                System.out.println("Sorry, that country is not found.");
                            }
                        } else {
                            System.out.println("Sorry, that country is not in the list.");
                        }
                        System.out.println("Enter the mode number:");
                        s2 = br.readLine();
                        break;

                    // Display the entire list
                    case 4:
                        System.out.println("List of countries and capitals:");
                        for (int i = 0; i < countries.size(); i += 2) {
                            System.out.println(countries.get(i) + " — " + countries.get(i + 1));
                        }
                        System.out.println("Enter the mode number:");
                        s2 = br.readLine();
                        break;

                    case 0:
                        System.out.println("Exiting the program.");
                        break;

                    default:
                        System.out.println("Invalid mode number. Please try again:");
                        s2 = br.readLine();
                        break;
                }
            } while (!s2.equals("0"));

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}