package com.example.NasaInterview;

import com.example.NasaInterview.Model.Nasa.NearEarthObjectFeed;
import com.example.NasaInterview.Service.Nasa.NearEarthObjectService;
import org.springframework.stereotype.Service;
import retrofit2.Response;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NasaNearEarthObject implements NearEarthObject {

    private final AsteroidMapper asteroidMapper;
    private final NearEarthObjectService nearEarthObjectService;

    public NasaNearEarthObject(AsteroidMapper asteroidMapper, NearEarthObjectService nearEarthObjectService) {
        this.asteroidMapper = asteroidMapper;
        this.nearEarthObjectService = nearEarthObjectService;
    }

    @Override
    public Asteroid getNearEarthObject(String id) throws IOException {

        Response<com.example.NasaInterview.Model.Nasa.NearEarthObject> response = nearEarthObjectService.nearEarthObject(id, "DEMO_KEY").execute();

        return asteroidMapper.convert(response.body());
    }

    @Override
    public List<Asteroid> getNearEarthObjectListToday() throws IOException {

        Response<NearEarthObjectFeed> response = nearEarthObjectService.feedToday("false", "DEMO_KEY").execute();

        return getAsteroidList(response);
    }

    @Override
    public Boolean IsDangerousObjectImpactLikely(String startDate) throws IOException {

        Response<NearEarthObjectFeed> response = nearEarthObjectService.feed(startDate,"", "false", "DEMO_KEY").execute();

        var asteroidList =  getAsteroidList(response);

        return asteroidList.stream().anyMatch(ast -> {
            if( ast.getImpactType().ordinal() >= ImpactType.LIFEKILLER.ordinal() ){
                return true;
            }

            return false;
        });
    }

    private List<Asteroid> getAsteroidList(Response<NearEarthObjectFeed> response) {
        return response.body().getNearEarthObjects().values()
                .stream()
                .flatMap(Collection::stream)
                .map(asteroidMapper::convert)
                .collect(Collectors.toList());
    }
}
