package com.example.compose2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose2.ui.theme.Compose2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Compose2Theme {
                Column(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.secondary)
                        .padding(top = 28.dp, start = 12.dp, end = 12.dp)
                        .fillMaxSize()
                ) {
                    ExpandableCard(
                        "My Title",
                        description = "\"Lorem Ipsum is simply dummy text of the printing and\" +\n" +
                                "                        \" typesetting industry. Lorem Ipsum has been the industry's standard\" +\n" +
                                "                        \" dummy text ever since the 1500s, when an unknown printer took a galley\""
                    )
                }
            }
        }
    }
}

@Composable
fun SuperScriptText(
    normalText: String,
    superText: String,
    superFontSize: TextUnit = MaterialTheme.typography.bodySmall.fontSize,
    superFontWeight: FontWeight = FontWeight.Bold,
){
    Text(buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                fontSize = superFontSize
            )
        ){
            append(normalText)
        }
        withStyle(
            style = SpanStyle(
                fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                fontWeight = superFontWeight,
                baselineShift = BaselineShift.Subscript
            )
        ){
            append(superText)
        }
    },
        modifier = Modifier.padding(top = 30.dp))
}

@Composable
fun TextComposableTest(){
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.app_name),
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primary)
                .padding(24.dp)
                .width(200.dp),
            color = Color.White,
            fontSize = 24.sp,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    Compose2Theme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.secondary)
                .padding(top = 28.dp, start = 12.dp, end = 12.dp)
                .fillMaxSize()
        ) {
            ExpandableCard(
                title = "My Title",
                description = "\"Lorem Ipsum is simply dummy text of the printing and\" +\n" +
                        "                        \" typesetting industry. Lorem Ipsum has been the industry's standard\" +\n" +
                        "                        \" dummy text ever since the 1500s, when an unknown printer took a galley\""
            )
        }

    }
}