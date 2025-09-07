package com.cfs.WeatherApp.dto;

import java.util.List;

public class WeatherForeCast {

    private WeatherResponse weatherResponse;
    private List<DaysTemp> daysTemp;

    public WeatherForeCast() {

    }

    public WeatherForeCast(WeatherResponse weatherResponse, List<DaysTemp> daysTemp) {
        this.weatherResponse = weatherResponse;
        this.daysTemp = daysTemp;
    }

    public WeatherResponse getWeatherResponse() {
        return weatherResponse;
    }

    public void setWeatherResponse(WeatherResponse weatherResponse) {
        this.weatherResponse = weatherResponse;
    }

    public List<DaysTemp> getDaysTemp() {
        return daysTemp;
    }

    public void setDaysTemp(List<DaysTemp> daysTemp) {
        this.daysTemp = daysTemp;
    }
}
