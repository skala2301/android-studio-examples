package com.example.compose_article_tutorial_1_quiz_3

/**
 * Set the entire quadrant (start, end, top, and bottom) to a 16dp padding.
 * Center align all of the content vertically and horizontally in each quadrant.
 * Format the first Text composable in bold and set it to a 16dp padding bottom.
 * Set the second Text composable to a Default font size.
**/

import android.os.Bundle
import android.support.v4.os.IResultReceiver2.Default
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.compose_article_tutorial_1_quiz_3.ui.theme.Compose_Article_Tutorial_1_Quiz_3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Compose_Article_Tutorial_1_Quiz_3Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(0.5f)
                        ) {
                            Row {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .weight(0.5f)
                                ) {
                                    MainCuadrant(
                                        title = stringResource(id = R.string.composable_text),
                                        text = stringResource(id = R.string.composable_text_description),
                                        modifier = Modifier.fillMaxWidth().fillMaxHeight().background(colorResource(id = R.color.color_a)),
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .weight(0.5f)
                                ) {
                                    MainCuadrant(
                                        title = stringResource(id = R.string.composable_row),
                                        text = stringResource(id = R.string.composable_row_description),
                                        modifier = Modifier.fillMaxWidth().fillMaxHeight().background(colorResource(id = R.color.color_b)),
                                    )
                                }
                            }
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(0.5f)
                        ) {
                            Row {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .weight(0.5f)
                                ) {
                                    MainCuadrant(
                                        title = stringResource(id = R.string.composable_image),
                                        text = stringResource(id = R.string.composable_image_description),
                                        modifier = Modifier.fillMaxWidth().fillMaxHeight().background(colorResource(id = R.color.color_c)),
                                    )
                                }

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .weight(0.5f)
                                ) {
                                    MainCuadrant(
                                        title = stringResource(id = R.string.composable_column),
                                        text = stringResource(id = R.string.composable_column_description),
                                        modifier = Modifier.fillMaxWidth().fillMaxHeight().background(colorResource(id = R.color.color_d)),

                                        )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun MainCuadrant(title: String,
                 text: String,
                 modifier: Modifier = Modifier,
                 internalBackground : Color = Color.Transparent ) {
    Column(modifier = modifier
        .padding(16.dp)
        .background(internalBackground),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ){
        Text(
            text = title,
            color = Color.Blue,
            modifier = Modifier.padding(
                bottom = 16.dp
            ),
            fontWeight = FontWeight.Bold
        )
        Text(
            text = text,
            color = Color.Blue,
            fontSize = TextUnit.Unspecified,
            textAlign = TextAlign.Justify,)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

    Compose_Article_Tutorial_1_Quiz_3Theme {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(0.5f)
            ) {
                Row {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.5f)
                    ) {
                        MainCuadrant(
                            title = stringResource(id = R.string.composable_text),
                            text = stringResource(id = R.string.composable_text_description),
                            modifier = Modifier.fillMaxWidth().fillMaxHeight().background(colorResource(id = R.color.color_a)),
                        )
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.5f)
                    ) {
                        MainCuadrant(
                            title = stringResource(id = R.string.composable_row),
                            text = stringResource(id = R.string.composable_row_description),
                            modifier = Modifier.fillMaxWidth().fillMaxHeight().background(colorResource(id = R.color.color_a)),
                        )
                    }
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(0.5f)
            ) {
                Row {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.5f)
                    ) {
                        MainCuadrant(
                            title = stringResource(id = R.string.composable_image),
                            text = stringResource(id = R.string.composable_image_description),
                            modifier = Modifier.fillMaxWidth().fillMaxHeight().background(colorResource(id = R.color.color_a)),
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.5f)
                    ) {
                        MainCuadrant(
                            title = stringResource(id = R.string.composable_column),
                            text = stringResource(id = R.string.composable_column_description),
                            modifier = Modifier.fillMaxWidth().fillMaxHeight().background(colorResource(id = R.color.color_a)),

                            )
                    }
                }
            }
        }
    }

}
