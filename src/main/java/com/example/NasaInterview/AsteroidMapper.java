package com.example.NasaInterview;

import com.example.NasaInterview.Model.Nasa.CloseApproachDatum;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsteroidMapper {

    public Asteroid convert(com.example.NasaInterview.Model.Nasa.NearEarthObject nearEarthObject) {

        final Asteroid asteroid = new Asteroid();

        asteroid.setImpactType(mapToImpactEnum(nearEarthObject.getIsPotentiallyHazardousAsteroid(),
                nearEarthObject.getEstimatedDiameter().getMeters().getEstimatedDiameterMin()));
        asteroid.setName(nearEarthObject.getName());
        final List<CloseApproachDatum> approachDataList = nearEarthObject.getCloseApproachData();
        final CloseApproachDatum approachDatum = approachDataList.get(0);
        asteroid.setVelocityMilesPerHour(Float.valueOf(approachDatum.getRelativeVelocity().getMilesPerHour()));
        asteroid.setMissDistanceInMiles(Float.valueOf(approachDatum.getMissDistance().getMiles()));
        return asteroid;
    }

    private ImpactType mapToImpactEnum(boolean isHazard, Double diameterInMetres) {
        return ImpactType.determineThreat(isHazard,diameterInMetres.intValue());
    }
}
