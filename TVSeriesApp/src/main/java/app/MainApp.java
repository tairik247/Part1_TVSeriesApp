package app;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Series seriesManager = new Series();

        while (true) {
            System.out.println("\nLATEST SERIES 2025");
            System.out.println("*********************");
            System.out.println("Enter (1) to launch menu or any other key to exit");

            String choice = sc.nextLine();
            if (!choice.equals("1")) {
                System.out.println("Application closed.");
                break;
            }

            System.out.println("\nPlease select one of the following menu items");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a new series");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application");

            String option = sc.nextLine();

            switch (option) {
                case "1": seriesManager.captureSeries(); break;
                case "2":
                    System.out.print("Enter the series id to search: ");
                    String searchId = sc.nextLine();
                    SeriesModel found = seriesManager.getSeriesById(searchId);
                    if (found != null) System.out.println(found);
                    else System.out.println("Series not found.");
                    break;
                case "3":
                    System.out.print("Enter series id to update: ");
                    String upId = sc.nextLine();
                    if (!seriesManager.updateSeriesById(upId, "Updated Name", 10, 20)) {
                        System.out.println("Update failed, series not found.");
                    }
                    break;
                case "4":
                    System.out.print("Enter series id to delete: ");
                    String delId = sc.nextLine();
                    if (seriesManager.deleteSeriesById(delId))
                        System.out.println("Series deleted.");
                    else
                        System.out.println("Delete failed, series not found.");
                    break;
                case "5": seriesManager.seriesReport(); break;
                case "6": System.exit(0);
                default: System.out.println("Invalid option.");
            }
        }
        sc.close();
    }
}
