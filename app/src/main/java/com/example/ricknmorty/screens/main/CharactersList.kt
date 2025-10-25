package com.example.ricknmorty.screens.main

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.ricknmorty.R

@Composable
fun CharactersList() {
	Scaffold(
		topBar = {},
		floatingActionButton = {
			Button(
				onClick = {}
			) {
				Icon(
					painter = painterResource(R.drawable.filter_alt_24px),
					contentDescription = null
				)
			}
		}
	) { innerPaddingValues ->
		LazyVerticalGrid(
			columns = GridCells.Fixed(2),
			modifier = Modifier.padding(innerPaddingValues)
		) { }
	}
}