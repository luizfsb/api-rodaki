package com.rodaki.api.repository;

import com.rodaki.api.dto.StationSearchRequest;
import com.rodaki.api.entity.Station;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StationSpecification {
    public static Specification<Station> filter(StationSearchRequest stationSearchRequest){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (Objects.nonNull(stationSearchRequest.searchString()) && !stationSearchRequest.searchString().isBlank()) {
                String pattern = "%" + stationSearchRequest.searchString().trim().toLowerCase() + "%";

                Predicate byName = cb.like(cb.lower(root.get("stationName")), pattern);
                Predicate byDistrict = cb.like(cb.lower(root.get("stationDistrict")), pattern);
                predicates.add(cb.or(byName, byDistrict));
            }

            return cb.and(predicates.toArray(Predicate[]::new));
        };
    }
}
