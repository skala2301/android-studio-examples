/*
*THIS IS A QUIZ FROM ANDROID REFERENCE PAGE
*Set the image to fill the entire screen's width.
*Set the first Text composable to a 24sp font size and 16dp padding (start, end, bottom, and top).
*Set the second Text composable to a default font size, 16dp padding(start and end), and Justify text align.
*Set the third Text composable to a default font size, 16dp padding (start, end, bottom, and top), and Justify text align.
*Source: https://developer.android.com/codelabs/basic-android-kotlin-compose-composables-practice-problems?continue=https%3A%2F%2Fdeveloper.android.com%2Fcourses%2Fpathways%2Fandroid-basics-compose-unit-1-pathway-3%23codelab-https%3A%2F%2Fdeveloper.android.com%2Fcodelabs%2Fbasic-android-kotlin-compose-composables-practice-problems#1
* Material:
* Image used: https://github.com/google-developer-training/basic-android-kotlin-compose-training-practice-problems/blob/main/Unit%201/Pathway%203/ComposeArticle/app/src/main/res/drawable-nodpi/bg_compose_background.png
*
*/

package com.example.compose_article_tutorial_1_quiz_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.FlowRowScopeInstance.align
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose_article_tutorial_1_quiz_1.ui.theme.Compose_Article_Tutorial_1_Quiz_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Compose_Article_Tutorial_1_Quiz_1Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(
                        modifier = Modifier.verticalScroll(rememberScrollState())
                    ){
                        TopImage()
                        HeaderText(stringResource(id = R.string.article_title))
                        DescriptionText(stringResource(id = R.string.article_description))
                        BodyText(stringResource(id = R.string.article_body))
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
fun TestText(message: String, modifier: Modifier = Modifier){
    Text(text = message)
}

@Composable
fun HeaderText(message: String, modifier: Modifier = Modifier){
    //Set the first Text composable to a 24sp font size and 16dp padding (start, end, bottom, and top).
    Text(text = message,
        fontSize = 24.sp,
        modifier = Modifier.padding(16.dp))
}
@Composable
fun DescriptionText(message: String, modifier: Modifier = Modifier){
    //Set the second Text composable to a default font size, 16dp padding(start and end), and Justify text align.
    Text(
        text = message,
        fontSize = 18.sp,
        textAlign = TextAlign.Justify,
        modifier = Modifier.padding(
            start = 16.dp,
            end = 16.dp
        )
    )

}
@Composable
fun BodyText(message: String, modifier: Modifier = Modifier){
    //Set the third Text composable to a default font size,
    // 16dp padding (start, end, bottom, and top), and Justify text align.
    Text(
        text = message,
        fontSize = 16.sp,
        textAlign = TextAlign.Justify,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun TopImage(modifier: Modifier = Modifier){
    Image(
        painter = painterResource(R.drawable.bg_compose_background) ,
        contentDescription = null)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Compose_Article_Tutorial_1_Quiz_1Theme {
        Column(
        modifier = Modifier.verticalScroll(rememberScrollState())
        ){
            TopImage()
            HeaderText(stringResource(id = R.string.article_title))
            DescriptionText(stringResource(id = R.string.article_description))
            BodyText(stringResource(id = R.string.article_body))
        }

    }
}