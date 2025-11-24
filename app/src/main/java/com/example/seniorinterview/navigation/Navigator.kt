package com.example.seniorinterview.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.seniorinterview.composables.HotelListScreen
import com.example.seniorinterview.composables.HotelAddressDetailScreen
import com.example.seniorinterview.data.HotelDetailAddress2
import com.example.seniorinterview.data.Hotel2
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.net.URLEncoder
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun Navigator(hotels: List<Hotel2>, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "hotelList") {
        composable("hotelList") {
            HotelListScreen(
                hotels = hotels,
                onHotelClick = { address: HotelDetailAddress2? ->
                    val addressDetail = HotelDetailAddress2(
                        firstAddressLine = address?.firstAddressLine.orEmpty(),
                        countryName = address?.countryName.orEmpty(),
                        countryAlpha3Code = address?.countryAlpha3Code.orEmpty(),
                        city = address?.city.orEmpty(),
                        postalCode = address?.postalCode.orEmpty()
                    )
                    val addressJson = Json.encodeToString(addressDetail)
                    val encoded = URLEncoder.encode(addressJson, StandardCharsets.UTF_8.toString())
                    navController.navigate("hotelDetail/$encoded")
                },
                modifier = Modifier
            )
        }
        composable(
            "hotelDetail/{address}",
            arguments = listOf(navArgument("address") { type = NavType.StringType })
        ) { backStackEntry ->
            val encoded = backStackEntry.arguments?.getString("address") ?: ""
            val addressJson = URLDecoder.decode(encoded, StandardCharsets.UTF_8.toString())
            val address = Json.decodeFromString<HotelDetailAddress2>(addressJson)
            HotelAddressDetailScreen(address)
        }
    }
}
