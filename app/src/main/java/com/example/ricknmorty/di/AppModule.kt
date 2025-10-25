package com.example.ricknmorty.di

import com.example.ricknmorty.Constants.BASE_URL
import com.example.ricknmorty.repo.RicknMortyApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppModule {
	fun provideRetrofitClient(): RicknMortyApi {
		return Retrofit.Builder()
			.baseUrl(BASE_URL)
			.addConverterFactory(GsonConverterFactory.create())
			.build()
			.create(RicknMortyApi::class.java)
	}
}