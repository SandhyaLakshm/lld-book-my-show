package service;

import entities.City;
import entities.Screen;
import entities.Show;
import entities.Theatre;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SearchService {
    private Map<City,List<Theatre>> cityTheatreMap;

    public void intializeCityTheatreMap(){

        List<Screen> kamalaScreens=new ArrayList<>();
        kamalaScreens.add(new Screen(1,10));
        kamalaScreens.add(new Screen(2,8));
        Theatre kamala=new Theatre(1,"Kamala Cinemas",kamalaScreens,City.CHENNAI);
        cityTheatreMap.computeIfAbsent(City.CHENNAI,city -> new ArrayList<>()).add(kamala);

        List<Screen> avmScreens=new ArrayList<>();
        avmScreens.add(new Screen(1,5));
        avmScreens.add(new Screen(2,3));
        Theatre avm=new Theatre(1,"AVM Cinemas",avmScreens,City.CHENNAI);
        cityTheatreMap.computeIfAbsent(City.CHENNAI,city -> new ArrayList<>()).add(avm);

        List<Screen> inoxScreens=new ArrayList<>();
        inoxScreens.add(new Screen(1,2));
        Theatre inox=new Theatre(1,"INOX Cinemas",inoxScreens,City.BANGLORE);
        cityTheatreMap.computeIfAbsent(City.BANGLORE,city -> new ArrayList<>()).add(inox);

        List<Screen> pvrScreens=new ArrayList<>();
        pvrScreens.add(new Screen(1,3));
        pvrScreens.add(new Screen(2,4));
        Theatre pvr=new Theatre(1,"PVR Cinemas",kamalaScreens,City.BANGLORE);
        cityTheatreMap.computeIfAbsent(City.BANGLORE,city -> new ArrayList<>()).add(kamala);

    }

    public void intializeMoviesAndShows(){

    }

    public List<Show> getAvailability(String movieName,City city){
        List<Show> shows=new ArrayList<>();

        return shows;
    }
}
