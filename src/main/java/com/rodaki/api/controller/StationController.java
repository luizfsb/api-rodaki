package com.rodaki.api.controller;

import com.rodaki.api.dto.StationResponse;
import com.rodaki.api.dto.StationSearchRequest;
import com.rodaki.api.service.StationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/station")
@RequiredArgsConstructor
public class StationController {

    private final StationService stationService;

    @PostMapping("/search")
    public ResponseEntity<List<StationResponse>> search(@RequestBody StationSearchRequest stationSearchRequest){
        return ResponseEntity.ok(stationService.search(stationSearchRequest));
    }
}
