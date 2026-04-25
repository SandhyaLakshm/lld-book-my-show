package entities;

import java.util.List;

public class Theatre {

    private int theatreId;
    private String theatreName;
    private List<Screen> screens;
    private List<Show> shows;
    private City city;

    public Theatre(int theatreId, String theatreName, List<Screen> screens, City city) {
        this.theatreId = theatreId;
        this.theatreName = theatreName;
        this.screens = screens;
        this.city = city;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public void setScreens(List<Screen> screens) {
        this.screens = screens;
    }

    public List<Show> getShows() {
        return shows;
    }

    public void setShows(List<Show> shows) {
        this.shows = shows;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }
}
