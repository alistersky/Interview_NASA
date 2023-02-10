package com.example.NasaInterview;

import org.springframework.stereotype.Service;

@Service
public class AsteroidMapper {

    public Asteroid convert(com.example.NasaInterview.Model.Nasa.NearEarthObject nearEarthObject) {
        String neoName = nearEarthObject.getName();
        String neoId = nearEarthObject.getId();
        assert(nearEarthObject.getCloseApproachData().size()>0);
        Float velocityMilesPerHour = Float.valueOf(nearEarthObject.getCloseApproachData().get(0).getRelativeVelocity().getMilesPerHour());
        Float missingMilesInHour = Float.valueOf(nearEarthObject.getCloseApproachData().get(0).getMissDistance().getMiles());

        Boolean isHazard = nearEarthObject.getIsPotentiallyHazardousAsteroid();
        Double sizeInMeters = nearEarthObject.getEstimatedDiameter().getMeters().getEstimatedDiameterMin();
        ImpactType impactType = mapToImpactEnum(isHazard, sizeInMeters);

        return new Asteroid(neoId, neoName, velocityMilesPerHour, missingMilesInHour, impactType);
    }

    private ImpactType mapToImpactEnum(boolean isHazard, Double diameterInMetres) {
        return ImpactType.determineThreat(isHazard,diameterInMetres.intValue());
    }
}
