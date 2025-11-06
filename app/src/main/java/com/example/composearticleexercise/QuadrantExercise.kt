package com.example.composearticleexercise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.unit.dp
import com.example.composearticleexercise.ui.theme.ComposeArticleExerciseTheme

class QuadrantExercise : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            ComposeArticleExerciseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                )
                {
                    QuadrantScreen(
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }

    @Composable
    fun QuadrantScreen(modifier: Modifier = Modifier) {
        val topLeftTitle = stringResource(R.string.quadrant_top_left_title)
        val topLeftText = stringResource(R.string.quadrant_top_left_text)
        val topLeftColor = colorResource(R.color.top_left)
        val topRightTitle = stringResource(R.string.quadrant_top_right_title)
        val topRightText = stringResource(R.string.quadrant_top_right_text)
        val topRightColor = colorResource(R.color.top_right)
        val bottomLeftTitle = stringResource(R.string.quadrant_bottom_left_title)
        val bottomLeftText = stringResource(R.string.quadrant_bottom_left_text)
        val bottomLeftColor = colorResource(R.color.bottom_left)
        val bottomRightTitle = stringResource(R.string.quadrant_bottom_right_title)
        val bottomRightText = stringResource(R.string.quadrant_bottom_right_text)
        val bottomRightColor = colorResource(R.color.bottom_right)

        Column()
        {
            Row(
                modifier = modifier.weight(50f)
            )
            {
                QuadrantTile(topLeftTitle, topLeftText, topLeftColor, modifier.weight(50f))
                QuadrantTile(topRightTitle, topRightText, topRightColor, modifier.weight(50f))
            }
            Row(
                modifier.weight(50f)
            )
            {
                QuadrantTile(bottomLeftTitle, bottomLeftText, bottomLeftColor, modifier.weight(50f))
                QuadrantTile(bottomRightTitle, bottomRightText, bottomRightColor, modifier.weight(50f))
            }
        }
    }

    @Composable
    fun QuadrantTile(title: String, text: String, color: Color, modifier: Modifier = Modifier){
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = modifier
                .background(color)
                .padding(all = 16.dp)
                .fillMaxSize()
        ){
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 16.dp)
            )
            Text(
                text = text,
                textAlign = TextAlign.Justify
            )
        }
    }


    @Preview(showBackground = true)
    @Composable
    fun ShowPreview(){
        ComposeArticleExerciseTheme {
            QuadrantScreen(Modifier.fillMaxSize())
        }
    }
}