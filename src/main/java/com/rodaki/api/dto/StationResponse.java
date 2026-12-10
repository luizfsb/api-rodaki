package com.rodaki.api.dto;

public record StationResponse(
        Long stationId,
        String stationName,
        String stationDistrict,
        String stationAddress,
        Double positionLat,
        Double positionLng,
        Integer qtdBike,
        Integer qtdScooter
) {
}
