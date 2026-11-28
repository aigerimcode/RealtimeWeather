package com.example.realtimeweather

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.realtimeweather.api.NetworkResponse
import com.example.realtimeweather.api.WeatherModel
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import coil.compose.AsyncImage
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.TextButton
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.LocalDate
import java.util.Locale

import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip

import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect



@Composable
fun WeatherPage(viewModel: WeatherViewModel) {

    var city by remember{
        mutableStateOf("")
    }
    val weatherResult = viewModel.weatherResult.observeAsState()

    val context = LocalContext.current
    val cityHistory = remember {
        CitySearchHistory(context)
    }

    val recentCities by cityHistory.cities.collectAsState(
        initial = emptyList()
    )

    LaunchedEffect(weatherResult.value) {
        val result = weatherResult.value

        if (result is NetworkResponse.Success) {
            cityHistory.saveCity(result.data.location.name)
        }
    }

    val keyboardController = LocalSoftwareKeyboardController.current
    var selectedBackground by remember { mutableStateOf(1) }
    val backgroundRes = when (selectedBackground) {
        1 -> R.drawable.background_6
        2 -> R.drawable.background_2
        3 -> R.drawable.background_3
        4 -> R.drawable.background_4
        5 -> R.drawable.background_5
        6 -> R.drawable.background_1
        7 -> R.drawable.background_7
        8 -> R.drawable.background_8
        else -> R.drawable.background_6
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(id = backgroundRes),
                contentScale = ContentScale.Crop
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = city,
                onValueChange = {
                    city = it
                },
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text(
                        text = "Search for a city...",
                        color = Color.LightGray
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFF74D7FF),
                    unfocusedBorderColor = Color.Transparent,
                    focusedContainerColor = Color(0xCC172B40),
                    unfocusedContainerColor = Color(0xCC172B40),
                    cursorColor = Color.White
                )
            )

            Spacer(modifier = Modifier.width(10.dp))

            IconButton(
                onClick = {
                    if (city.isNotBlank()) {
                        viewModel.getData(city)
                        keyboardController?.hide()
                    }
                },
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        color = Color(0xCC172B40),
                        shape = RoundedCornerShape(20.dp)
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = Color.White
                )
            }
        }
        if (recentCities.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text(
                    text = "Recent searches",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(recentCities) { recentCity ->
                        Text(
                            text = recentCity,
                            color = Color.White,
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xCC172B40))
                                .clickable {
                                    city = recentCity
                                    viewModel.getData(recentCity)
                                    keyboardController?.hide()
                                }
                                .padding(
                                    horizontal = 14.dp,
                                    vertical = 8.dp
                                )
                        )
                    }
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            (1..8).forEach { number ->
                Text(
                    text = number.toString(),
                    modifier = Modifier
                        .padding(horizontal = 5.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            if (selectedBackground == number) {
                                Color.White.copy(alpha = 0.3f)
                            } else {
                                Color.Black.copy(alpha = 0.3f)
                            }
                        )
                        .clickable {
                            selectedBackground = number
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        when(val result = weatherResult.value){
            is NetworkResponse.Error -> {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = "⚠️",
                        fontSize = 48.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Something went wrong",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Please check the city name or your internet connection.",
                        color = Color.LightGray,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
            is NetworkResponse.Loading -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(
                        color = Color(0xFF74D7FF),
                        strokeWidth = 4.dp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Getting weather...",
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }
            is NetworkResponse.Success -> {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    WeatherDetails(data = result.data, viewModel = viewModel)
                }
            }
            null -> {}
        }
    }
}
@Composable
fun WeatherDetails(data : WeatherModel, viewModel: WeatherViewModel) {
    var isCelsius by remember { mutableStateOf(true) }
    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Location",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "${data.location.name}, ${data.location.country}",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
            IconButton(
                onClick = {
                    viewModel.getData(data.location.name)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Refresh weather",
                    tint = Color(0xFF74D7FF)
                )
            }
        }

        //Text(text = data.location.country, fontSize = 18.sp, color = Color.Gray)


        Spacer(modifier = Modifier.height(16.dp))
        AsyncImage(
            model = "https:${data.current.condition.icon}",
            contentDescription = data.current.condition.text,
            modifier = Modifier.size(120.dp)
        )

        // Temperature
        Text(
            text = if (isCelsius) {
                "${data.current.temp_c}°C"
            } else {
                "${data.current.temp_f}°F"
            },
            fontSize = 50.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = { isCelsius = true }
            ) {
                Text(
                    text = "°C",
                    color = if (isCelsius) Color(0xFF74D7FF) else Color.LightGray,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "|",
                color = Color.LightGray
            )

            TextButton(
                onClick = { isCelsius = false }
            ) {
                Text(
                    text = "°F",
                    color = if (!isCelsius) Color(0xFF74D7FF) else Color.LightGray,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Text(
            text = "Feels like ${
                if (isCelsius) data.current.feelslike_c
                else data.current.feelslike_f
            }°",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Yellow
        )



        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = data.current.condition.text,
            fontSize = 24.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xCC172B40)
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Weather Details",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    WeatherInfoCard(
                        title = "Humidity",
                        value = "${data.current.humidity}%",
                        emoji = "💧",
                        modifier = Modifier.weight(1f)
                    )

                    WeatherInfoCard(
                        title = "Wind Speed",
                        value = "${data.current.wind_kph} km/h",
                        emoji = "💨",
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    WeatherInfoCard(
                        title = "Local Date",
                        value = data.location.localtime.substring(0, 10),
                        emoji = "📅",
                        modifier = Modifier.weight(1f)
                    )

                    WeatherInfoCard(
                        title = "Local Time",
                        value = data.location.localtime.substring(11, 16),
                        emoji = "🕒",
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

// Row 3: UV Index and Wind Direction
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    WeatherInfoCard(
                        title = "UV Index",
                        value = data.current.uv,
                        emoji = "☀️",
                        modifier = Modifier.weight(1f)
                    )

                    WeatherInfoCard(
                        title = "Wind Direction",
                        value = data.current.wind_dir,
                        emoji = "🧭",
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

// Row 4: Chance of Rain
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    WeatherInfoCard(
                        title = "Chance of Rain",
                        value = "${data.current.chance_of_rain}%",
                        emoji = "🌧️",
                        modifier = Modifier.weight(1f)
                    )

                    WeatherInfoCard(
                        title = "Precipitation",
                        value = "${data.current.precip_mm} mm",
                        emoji = "🌦️",
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Hourly Forecast",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(
                        start = 16.dp,
                        top = 24.dp,
                        bottom = 12.dp
                    )
                )
                HourlyForecast(data)
                DailyForecast(data)

            }
        }
    }
}

@Composable
fun HourlyForecast(data: WeatherModel) {
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

    val currentTime = LocalDateTime.parse(
        data.location.localtime,
        formatter
    )

    val hourlyForecast = data.forecast.forecastday
        .flatMap { it.hour }
        .filter {
            !LocalDateTime.parse(it.time, formatter).isBefore(currentTime)
        }
        .take(24)
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(hourlyForecast) { hour ->
            Column(
                modifier = Modifier
                    .background(
                        color = if (hour == hourlyForecast.first()) {
                            Color(0xCC315D7A)
                        } else {
                            Color(0xB3172B40)
                        },
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = hour.time.substringAfter(" "),
                    color = Color.White
                )

                AsyncImage(
                    model = "https:${hour.condition.icon}",
                    contentDescription = hour.condition.text,
                    modifier = Modifier.size(32.dp)
                )

                Text(
                    text = "${hour.temp_c}°C",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Rain: ${hour.chance_of_rain}%",
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
                Text(
                    text = "💨 ${hour.wind_kph} km/h",
                    color = Color.LightGray,
                    fontSize = 12.sp
                )

                Text(
                    text = hour.wind_dir,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
@Composable
fun DailyForecast(data: WeatherModel) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Daily Forecast",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                start = 16.dp,
                top = 24.dp,
                bottom = 12.dp
            )
        )

        data.forecast.forecastday.forEach { day ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = LocalDate.parse(day.date).format(
                        DateTimeFormatter.ofPattern("EEE, d MMM", Locale.getDefault())
                    ),
                    color = Color.White
                )

                AsyncImage(
                    model = "https:${day.day.condition.icon}",
                    contentDescription = day.day.condition.text,
                    modifier = Modifier.size(40.dp)
                )

                Text(
                    text = "${day.day.maxtemp_c}° / ${day.day.mintemp_c}°",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
@Composable
fun WeatherKeyVal(key : String, value : String){
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text= value, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(text= key, fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color.Gray)

    }
}

@Composable
fun WeatherInfoCard(
    title: String,
    value: String,
    emoji: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xB3172B40)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = emoji,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = title,
                fontSize = 13.sp,
                color = Color.LightGray,
                textAlign = TextAlign.Center
            )
        }
    }
}