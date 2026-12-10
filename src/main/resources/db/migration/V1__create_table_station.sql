create table public.station (
    station_id BIGSERIAL PRIMARY KEY,
    station_name VARCHAR(200) NOT NULL,
    station_district VARCHAR(200) NOT NULL,
    station_address VARCHAR(200) NOT NULL,
    position_lat DOUBLE PRECISION NOT NULL,
    position_lng DOUBLE PRECISION NOT NULL,
    qtd_bike INTEGER NOT NULL,
    qtd_scooter INTEGER NOT NULL
);