package com.cfs.WeatherApp.service;

import com.cfs.WeatherApp.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.forecast.url}")
    private String apiForecastUrl;

    private RestTemplate template = new RestTemplate();


    public String test(){
        return "Working fine bro...";
    }

    public WeatherResponse getData(String city) {
        String url = apiUrl+"?key="+apiKey+"&q="+city;
        Root response = template.getForObject(url, Root.class);
        WeatherResponse weatherResponse = new WeatherResponse();

        assert response != null;
        weatherResponse.setCity(response.getLocation().getName());
        weatherResponse.setRegion(response.getLocation().getRegion());
        weatherResponse.setCountry(response.getLocation().getCountry());
        weatherResponse.setCondition(response.getCurrent().getCondition().getText());
        weatherResponse.setTemperature(response.getCurrent().getTemp_c());

        return weatherResponse;
    }




    public WeatherForeCast getForeCast(String city, int days) {
        WeatherForeCast response = new WeatherForeCast();
        WeatherResponse weatherResponse = getData(city);
        response.setWeatherResponse(weatherResponse);

        List<DaysTemp> daysTempList = new ArrayList<>();

        String url = apiForecastUrl+"?key="+apiKey+"&q="+city+"&days="+days;
        Root apiResponse = template.getForObject(url, Root.class);
        Forecast forecast = apiResponse.getForecast();
        ArrayList<ForecastDay> forecastday = forecast.getForecastday();
        for(ForecastDay rs : forecastday){
            DaysTemp d = new DaysTemp();
            d.setDate(rs.getDate());
            d.setMinTemp(rs.getDay().getMintemp_c());
            d.setAvgTemp(rs.getDay().getAvgtemp_c());
            d.setMaxTemp(rs.getDay().getMaxtemp_c());
            daysTempList.add(d);
        }

        response.setDaysTemp(daysTempList);
        return response;
    }
}


