package com.example.NasaInterview;

import com.example.NasaInterview.Service.Nasa.NearEarthObjectService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

/**
 * Get NASA API data and convert to Asteroid(s)
 * */
@Service
public class NasaNearEarthObject implements NearEarthObject{

    private static final String API_KEY = "DEMO_KEY";

    //TODO - missing types and ctor definition
    private NearEarthObjectService nearEarthObjectService;
    private AsteroidMapper mapper;

    public NasaNearEarthObject(final NearEarthObjectService nearEarthObjectService, final AsteroidMapper mapper) {
        this.nearEarthObjectService = nearEarthObjectService;
        this.mapper = mapper;
    }

    @Override
    public Asteroid getNearEarthObject(String id) throws IOException {
        final com.example.NasaInterview.Model.Nasa.NearEarthObject earthObj = nearEarthObjectService.nearEarthObject(id, API_KEY).execute().body();
        return mapper.convert(earthObj);
    }

    @Override
    public List<Asteroid> getNearEarthObjectListToday(/*final  String detailed*/) throws IOException {
        return null; //nearEarthObjectService.feedToday(detailed, API_KEY).execute();
    }

    @Override
    public Boolean IsDangerousObjectImpactLikely(String startDate) throws IOException {
        return false; //TODO
    }
}
