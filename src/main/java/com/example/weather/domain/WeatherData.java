package com.example.weather.domain;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double temperature;
    private Double humidity;

    @Temporal(TemporalType.DATE)
    private Date date;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public WeatherData() {}

    public WeatherData(Double temperature, Double humidity, Date date) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.date = date;
    }

    public Long getId() { return id; }

    public Double getTemperature() { return temperature; }

    public void setTemperature(Double temperature) { this.temperature = temperature; }

    public Double getHumidity() { return humidity; }

    public void setHumidity(Double humidity) { this.humidity = humidity; }

    public Date getDate() { return date; }

    public void setDate(Date date) { this.date = date; }

    public Location getLocation() { return location; }

    public void setLocation(Location location) { this.location = location; }
}
