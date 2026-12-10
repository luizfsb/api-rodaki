package com.rodaki.api.mapper;

import com.rodaki.api.dto.StationResponse;
import com.rodaki.api.entity.Station;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StationMapper {
    List<StationResponse> toDtoList(List<Station> stationList);
    StationResponse toDto(Station station);
}
