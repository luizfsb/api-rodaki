package com.rodaki.api.service;

import com.rodaki.api.dto.StationSearchRequest;
import com.rodaki.api.mapper.StationMapper;
import com.rodaki.api.dto.StationResponse;
import com.rodaki.api.repository.StationRepository;
import com.rodaki.api.repository.StationSpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class StationService {

    private final StationRepository stationRepository;
    private final StationMapper stationMapper;

    public List<StationResponse> search(StationSearchRequest stationSearchRequest){
        try {
            return stationRepository.findBy(
                    StationSpecification.filter(stationSearchRequest),
                    query -> query.as(StationResponse.class).all());
        } catch (Exception e) {
            log.error("Não foi possível buscar as estações", e);
            throw new RuntimeException("Não foi possível buscar as estações", e);
        }
    }
}
