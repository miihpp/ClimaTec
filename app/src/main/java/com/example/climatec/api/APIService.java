package com.example.climatec.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface APIService {
    @GET("v1/forecast")

    Call<HttpResponse> getCurrentWeather(
    @Query("longitude") double latitude,
    @Query("latitude") double longitude,
    @Query("current") String currentParams
    );
}

