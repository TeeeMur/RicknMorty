package com.example.ricknmorty.model

data class QueryCharactersInfo(
	val count: Int,
	val pages: Int,
	val next: String?,
	val prev: String?
)
