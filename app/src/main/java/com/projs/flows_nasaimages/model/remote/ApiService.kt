package com.projs.flows_nasaimages.model.remote

import androidx.room.Query
import com.projs.flows_nasaimages.model.ApodResponse
import retrofit2.http.GET

interface ApiService {

    @GET("planetary/apod")
    suspend fun getLatest(
        @retrofit2.http.Query("api_key") apiKey: String,
        @retrofit2.http.Query("count") count: Int,
        @retrofit2.http.Query("thumbs") thumbs: Boolean = true
    ): List<ApodResponse>
}