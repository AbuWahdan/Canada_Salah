package com.example.canadasalah.presentation.components.mainscreencomponents

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.canadasalah.R
import com.example.canadasalah.domain.PrayerTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
 fun PrayerTimeCard(
    modifier: Modifier=Modifier,
    prayer: PrayerTime,
 ) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (prayer.isNextPrayer) colorResource(id = R.color.PrimaryGreen) else colorResource(id = R.color.white)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = prayer.name,
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (prayer.isNextPrayer) Color.White else colorResource(id = R.color.TextDark),
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.sp
                )
                if (prayer.isNextPrayer) {
                    Text(
                        text = "Next Prayer",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White
                    )
                }
            }

            Text(
                text = prayer.time!!.format(DateTimeFormatter.ofPattern("h:mm a")),
                style = MaterialTheme.typography.headlineSmall,
                color = if (prayer.isNextPrayer) Color.White else colorResource(id = R.color.PrimaryGreen),
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}



@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun PreviewPrayerTimeCard() {
    PrayerTimeCard(
        prayer = PrayerTime("Fajr", LocalTime.of(5, 30))
    )
}
