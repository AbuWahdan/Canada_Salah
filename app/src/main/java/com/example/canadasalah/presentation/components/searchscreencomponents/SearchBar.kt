package com.example.canadasalah.presentation.components.searchscreencomponents

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.canadasalah.R

@Composable
 fun SearchBar(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    onClickFetch:()->Unit={}
) {
    TextField(
        value = searchQuery,
        onValueChange = {onSearchQueryChange(searchQuery)},
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(16.dp)),
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = colorResource(R.color.PrimaryGreen)
            )
        },
        placeholder = {
            Text(
                text = "Search by name ",
                color = colorResource(R.color.TextLight)
            )
        },

        keyboardActions = KeyboardActions(
            onSearch = { onClickFetch /* Handle search */ }
        ),
        singleLine = true
    )
}
