package com.example.ricknmorty.model

data class QueryCharactersResult(
	val info: QueryCharactersInfo,
	val results: List<CharacterInfo>
)
