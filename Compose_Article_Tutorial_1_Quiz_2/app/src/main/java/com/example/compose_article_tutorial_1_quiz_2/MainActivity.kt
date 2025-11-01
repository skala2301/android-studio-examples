/*
Center align all of the content vertically and horizontally on the screen.
Set the first Text composable to a Bold font weight, 24dp padding top, and 8dp padding bottom.
Set the second Text composable to a 16sp font size.
*/

package com.example.compose_article_tutorial_1_quiz_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose_article_tutorial_1_quiz_2.ui.theme.Compose_Article_Tutorial_1_Quiz_2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Compose_Article_Tutorial_1_Quiz_2Theme {
                // A surface container using the 'background' color from the theme

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        TaskImage()
                        MainMessage(
                            message = stringResource(R.string.message_success)
                        )
                        CongratulationMessage(
                            message = stringResource(R.string.message_ok)
                        )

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
fun TaskImage(modifier: Modifier = Modifier) {
    Image(painter = painterResource(id = R.drawable.ic_task_completed),
        contentDescription = null)
}

//Set the first Text composable to a Bold font weight, 24dp padding top, and 8dp padding bottom.
@Composable
fun MainMessage(message: String, modifier: Modifier = Modifier) {
    Text(
        text = message,
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold,
        modifier = modifier.padding(
            top = 24.dp,
            bottom = 8.dp
        )
    )
}

//Set the second Text composable to a 16sp font size.
@Composable
fun CongratulationMessage(message: String, modifier: Modifier = Modifier) {
    Text(
        text = message,
        textAlign = TextAlign.Center,
        fontSize = 16.sp,
        modifier = modifier
    )
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Compose_Article_Tutorial_1_Quiz_2Theme {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            TaskImage()
            MainMessage(stringResource(R.string.message_success))
            CongratulationMessage(message = stringResource(R.string.message_ok))
            
        }
    }
}