package com.rodaki.api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "station")
@Data
public class Station {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "station_id", nullable = false)
    private Long stationId;

    @Column(name = "station_name", nullable = false)
    private String stationName;

    @Column(name = "station_district", nullable = false)
    private String stationDistrict;

    @Column(name = "station_address", nullable = false)
    private String stationAddress;

    @Column(name = "position_lat", nullable = false)
    private Double positionLat;

    @Column(name = "position_lng", nullable = false)
    private Double positionLng;

    @Column(name = "qtd_bike", nullable = false)
    private Integer qtdBike;

    @Column(name = "qtd_scooter", nullable = false)
    private Integer qtdScooter;
}
