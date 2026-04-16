package com.projs.flows_nasaimages.di

import com.projs.flows_nasaimages.model.remote.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.internal.connection.retryTlsHandshake
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val API_KEY = "CPWfPUWg8S9qrCI93FHM1ZCRmswl9aVJhGgovCLG"
    private const val BASE_URL = "https://api.nasa.gov/"

    @Provides
    fun provideOkHttpClient(): OkHttpClient=
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level= HttpLoggingInterceptor.Level.BODY
            })
            .build()

    @Provides
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit=
        Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .baseUrl(BASE_URL)
            .build()

    @Provides
    fun provideApi(retrofit: Retrofit): ApiService=
        retrofit.create(ApiService::class.java)

    @Provides
    fun provideKey(): String= API_KEY
}