package com.example.ricknmorty.model

data class CharacterInfo(
	val id: Long,
	val name: String,
	val status: String,
	val species: String,
	val type: String,
	val gender: String,
	val origin: CharacterOrigin,
	val location: CartoonLocation,
	val imageUrl: String,
	val episodes: List<String>,
	val url: String,
	val created: String
)
