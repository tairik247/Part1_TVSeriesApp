package app;

public class SeriesModel {
    private String seriesId;
    private String seriesName;
    private int seriesAge;
    private int numberOfEpisodes;

    public SeriesModel(String id, String name, int age, int episodes) {
        this.seriesId = id;
        this.seriesName = name;
        this.seriesAge = age;
        this.numberOfEpisodes = episodes;
    }

    public String getSeriesId() { return seriesId; }
    public String getSeriesName() { return seriesName; }
    public void setSeriesName(String name) { this.seriesName = name; }
    public int getSeriesAge() { return seriesAge; }
    public void setSeriesAge(int age) { this.seriesAge = age; }
    public int getNumberOfEpisodes() { return numberOfEpisodes; }
    public void setNumberOfEpisodes(int episodes) { this.numberOfEpisodes = episodes; }

    @Override
    public String toString() {
        return "\n*********************"
             + "\nSERIES ID: " + seriesId
             + "\nSERIES NAME: " + seriesName
             + "\nSERIES AGE RESTRICTION: " + seriesAge
             + "\nNUMBER OF EPISODES: " + numberOfEpisodes
             + "\n*********************";
    }
}
