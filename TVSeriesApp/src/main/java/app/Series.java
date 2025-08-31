package app;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    // Console-driven capture
    public void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.print("Enter the series id: ");
        String id = input.nextLine();

        System.out.print("Enter the series name: ");
        String name = input.nextLine();

        int age = validateAgeRestriction();

        System.out.print("Enter the number of episodes for " + name + ": ");
        int episodes = readInt();

        addSeries(id, name, age, episodes);
        System.out.println("\nSeries processed successfully!!!");
    }

    // === Exposed methods for tests ===
    public SeriesModel addSeries(String id, String name, int age, int episodes) {
        SeriesModel s = new SeriesModel(id, name, age, episodes);
        seriesList.add(s);
        return s;
    }

    public SeriesModel getSeriesById(String id) {
        return findSeriesById(id);
    }

    public boolean updateSeriesById(String id, String newName, int newAge, int newEpisodes) {
        SeriesModel found = findSeriesById(id);
        if (found != null) {
            found.setSeriesName(newName);
            found.setSeriesAge(newAge);
            found.setNumberOfEpisodes(newEpisodes);
            return true;
        }
        return false;
    }

    public boolean deleteSeriesById(String id) {
        SeriesModel found = findSeriesById(id);
        if (found != null) {
            seriesList.remove(found);
            return true;
        }
        return false;
    }

    public boolean isValidAge(int age) {
        return age >= 2 && age <= 18;
    }

    // === Console helper methods ===
    private int validateAgeRestriction() {
        int age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String inputAge = input.nextLine();

            try {
                age = Integer.parseInt(inputAge);
                if (isValidAge(age)) break;
                System.out.println("Invalid age restriction, must be between 2 and 18.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter a number.");
            }
        }
        return age;
    }

    private int readInt() {
        while (true) {
            String val = input.nextLine();
            try {
                return Integer.parseInt(val);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number: ");
            }
        }
    }

    private SeriesModel findSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.getSeriesId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }
        int count = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("\nSeries " + count);
            System.out.println("SERIES ID: " + s.getSeriesId());
            System.out.println("SERIES NAME: " + s.getSeriesName());
            System.out.println("SERIES AGE RESTRICTION: " + s.getSeriesAge());
            System.out.println("NUMBER OF EPISODES: " + s.getNumberOfEpisodes());
            count++;
        }
    }
}
