package com.example.NasaInterview;

import com.example.NasaInterview.Model.Nasa.NearEarthObjectFeed;
import com.example.NasaInterview.Service.Nasa.NearEarthObjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import retrofit2.Call;

import java.io.IOException;
import java.util.*;

/**
 * Get NASA API data and convert to Asteroid(s)
 * */
@Service
public class NasaNearEarthObject implements NearEarthObject{

    @Autowired
    NearEarthObjectService nearEarthObjectService;

    @Autowired
    AsteroidMapper asteroidMapper;

    final static String API_KEY = "DEMO_KEY";

    //TODO - missing types and ctor definition
    @Override
    public Asteroid getNearEarthObject(String id) throws IOException {
        Call<com.example.NasaInterview.Model.Nasa.NearEarthObject> nearEarthObjectCall = nearEarthObjectService.nearEarthObject(id, API_KEY);
        com.example.NasaInterview.Model.Nasa.NearEarthObject nearEarthObject = nearEarthObjectCall.execute().body();
        return asteroidMapper.convert(nearEarthObject);
    }

    @Override
    public List<Asteroid> getNearEarthObjectListToday() throws IOException {
        Call<NearEarthObjectFeed> nearEarthObjectFeedCall = nearEarthObjectService.feedToday(String.valueOf(Boolean.FALSE), API_KEY);
        NearEarthObjectFeed nearEarthObjectFeed = nearEarthObjectFeedCall.execute().body();
        Map<String, List<com.example.NasaInterview.Model.Nasa.NearEarthObject>> nearEarthObjectsMap = nearEarthObjectFeed.getNearEarthObjects();

        List<Asteroid> asteroids = new LinkedList<>();
        Collection<List<com.example.NasaInterview.Model.Nasa.NearEarthObject>> listCollection  = nearEarthObjectsMap.values();
        listCollection.forEach((neoList) -> {
            neoList.forEach((neo) -> {
                asteroids.add(asteroidMapper.convert(neo));
            });
        });
        return asteroids;
    }

    @Override
    public Boolean IsDangerousObjectImpactLikely(String startDate) throws IOException {
        Call<NearEarthObjectFeed> nearEarthObjectFeedCall = nearEarthObjectService.feed(startDate, String.valueOf(Boolean.FALSE), API_KEY);
        NearEarthObjectFeed nearEarthObjectFeed = nearEarthObjectFeedCall.execute().body();
//        nearEarthObjectFeed.
        return false; //TODO
    }
}
