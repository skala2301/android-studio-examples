package com.example.business_card_app_tutorial_1_project_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.business_card_app_tutorial_1_project_1.ui.theme.Business_Card_App_Tutorial_1_Project_1Theme
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Business_Card_App_Tutorial_1_Project_1Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PresentationCard(
                        name = "Carlos Iglesias",
                        subTitle = "Backend Developer",
                        phone = "(+503)7188-6876",
                        email = "krlos_2301@hotmail.com")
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

//in columns
@Composable
fun PresentationCard(
     name: String = "no name",
     subTitle: String = "non",
     phone: String = "0000-0000",
     email: String = "example@example.org") {
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(colorResource(id = R.color.color_background)),
        horizontalAlignment = Alignment.CenterHorizontally){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.5F),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center){
            Image(
                modifier = Modifier
                    .width(124.dp)
                    .background(Color(0xFF003366)),
                alignment = Alignment.TopCenter,
                painter = painterResource(id = R.drawable.android_logo),
                contentDescription = "Android Logo used for an example"
            )
            NameLabel(name)
            SubTitle(subTitle)
        }

        Footer(
            modifier = Modifier
            .weight(0.5F),
            phone,
            email)

    }
}

@Composable
fun NameLabel(name: String = "no name"){
    Text(
        text = name,
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun SubTitle(subTitle: String = "non"){
    Text(
        text = subTitle,
        color = colorResource(id = R.color.color_a),
        fontWeight = FontWeight.Bold)
}

@Composable
fun PhoneData(phone: String = "0000-0000", innerPadding: Dp = 0.dp){
    Row {
        Icon(
            Icons.Rounded.Phone,
            modifier = Modifier.padding(end = innerPadding),
            contentDescription = "A phone icon",
            tint = colorResource(id = R.color.color_a))
        Text(text = phone)

    }
}

@Composable
fun EmailData(email: String = "example@example.org", innerPadding: Dp = 0.dp){
    Row {
        Icon(Icons.Rounded.Email,
            modifier = Modifier.padding(end = innerPadding),
            contentDescription = "A phone icon",
            tint = colorResource(id = R.color.color_a))
        Text(text = email)
    }
}

@Composable
fun ShareData(url: String = "www.example.com", innerPadding: Dp = 0.dp){
    Row {
        Icon(Icons.Rounded.Share,
            modifier = Modifier.padding(end = innerPadding),
            contentDescription = "A phone icon",
            tint = colorResource(id = R.color.color_a))
        Text(text = url)
    }
}

@Composable
fun Footer(
    modifier: Modifier = Modifier,
    phone: String = "0000-0000",
    email: String = "example@example.org",
    innerPadding: Dp = 10.dp
    ){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        contentAlignment = Alignment.Center
        ){
        Column(
            modifier = Modifier,
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Bottom) {
            PhoneData(phone, innerPadding)
            ShareData(innerPadding = innerPadding)
            EmailData(email, innerPadding)
        }
    }


}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Business_Card_App_Tutorial_1_Project_1Theme {
        PresentationCard(
            name = "Carlos Iglesias",
            subTitle = "Backend Developer",
            phone = "(+503)7188-6876",
            email = "krlos_2301@hotmail.com")
    }
}