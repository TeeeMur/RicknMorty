@file:Suppress("SpellCheckingInspection")

package com.example.ricknmorty.repo

import com.example.ricknmorty.Constants.CATEGORY_CHARACTER
import com.example.ricknmorty.QueryConsts.SPECIES
import com.example.ricknmorty.QueryConsts.STATUS
import com.example.ricknmorty.QueryConsts.GENDER
import com.example.ricknmorty.QueryConsts.NAME
import com.example.ricknmorty.QueryConsts.TYPE
import com.example.ricknmorty.model.QueryCharactersResult
import retrofit2.http.GET
import retrofit2.http.Query

interface RicknMortyApi {

	@GET("/$CATEGORY_CHARACTER")
	fun getCharacters(
		@Query(NAME) name: List<String>?,
		@Query(STATUS) status: List<String>?,
		@Query(SPECIES) species: List<String>?,
		@Query(GENDER) gender: List<String>?,
		@Query(TYPE) type: List<String>?
	): QueryCharactersResult
}