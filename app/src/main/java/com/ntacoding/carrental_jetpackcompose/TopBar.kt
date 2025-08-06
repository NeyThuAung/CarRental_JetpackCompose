package com.ntacoding.carrental_jetpackcompose

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    modifier: Modifier = Modifier,
    scrollBehavior: TopAppBarScrollBehavior,
) {
    TopAppBar(
        scrollBehavior = scrollBehavior,
        modifier = modifier,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = Color.Transparent
        ),
        title = {
            var basicTextInput by remember {
                mutableStateOf("")
            }
            BasicTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(end = 14.dp)
                    .clip(RoundedCornerShape(100.dp))
                    .background(Color.Transparent)
                    .border(
                        width = 1.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(100.dp)
                    )
                    .padding(horizontal = 14.dp),
                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                value = basicTextInput,
                onValueChange = { newText ->
                    basicTextInput = newText
                },
                maxLines = 1,
                singleLine = true,
                textStyle = TextStyle(
                    color = Color.White,
                    fontSize = 18.sp
                ),
                decorationBox = { innerTextField ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            modifier = Modifier
                                .clickable {

                                }
                                .size(28.dp),
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                        )

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 5.dp)
                        ) {
                            if (basicTextInput.isEmpty()) {
                                Text(
                                    text = "Trending new cars",
                                    fontSize = 18.sp,
                                    color = MaterialTheme.colorScheme.onBackground.copy(0.5f)
                                )
                            }
                            innerTextField()
                        }

                        Icon(
                            modifier = Modifier
                                .clickable {
                                    basicTextInput = ""
                                }
                                .size(28.dp),
                            imageVector = Icons.Default.Mic,
                            contentDescription = null,
                        )

                    }
                }
            )
        }
    )
}
