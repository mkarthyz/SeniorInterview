package com.example.seniorinterview

import android.content.Context

import com.example.seniorinterview.data.Hotel2
import com.example.seniorinterview.data.HotelResponse2
import kotlinx.serialization.json.Json

fun parseHotelsFromJson2(json: String): List<Hotel2> {
    return try {
        val response = Json { ignoreUnknownKeys = true }
            .decodeFromString<HotelResponse2>(json)
        response.hotels
    } catch (e: Exception) {
        emptyList()
    }
}

fun loadJSONFromAsset(context: Context, fileName: String): String? {
    return try {
        context.assets.open(fileName).bufferedReader().use { it.readText() }
    } catch (ex: Exception) {
        null
    }
}