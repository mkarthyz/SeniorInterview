package com.example.seniorinterview.data

import android.annotation.SuppressLint
import com.example.seniorinterview.data.HotelDetailAddress2
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// --- Data classes (kotlinx.serialization) ---
@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class HotelResponse2(
    val hotels: List<Hotel2> = emptyList()
)

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class Hotel2(
    // the JSON sometimes includes both "hotelName" and "localizedHotelName" / "nonLocalizedName"
    @SerialName("hotelName") val hotelName: String? = null,
    @SerialName("localizedHotelName") val localizedHotelName: String? = null,
    @SerialName("nonLocalizedName") val nonLocalizedName: String? = null,

    @SerialName("thumbnailUrl") val thumbnailUrl: String? = null,
    @SerialName("largeThumbnailUrl") val largeThumbnailUrl: String? = null,

    @SerialName("shortDiscountMessage") val shortDiscountMessage: String? = null,
    @SerialName("discountMessage") val discountMessage: String? = null,

    @SerialName("lowRateInfo") val lowRateInfo: LowRateInfo2? = null,
    @SerialName("lowRate") val lowRate: String? = null,

    @SerialName("hotelGuestRating") val hotelGuestRating: String? = null,
    @SerialName("reviewTotal") val reviewTotal: String? = null,
    @SerialName("hotelStarRating") val hotelStarRating: String? = null,

    @SerialName("hotelAddress") val hotelAddress: HotelAddress2? = null,
    @SerialName("hotelDetailedAddress") val hotelDetailAddress2: HotelDetailAddress2? = null,

    @SerialName("hotelId") val hotelId: String? = null
)

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class LowRateInfo2(
    @SuppressLint("UnsafeOptInUsageError") @SerialName("priceToShowUsers") val priceToShowUsers: String? = null,
    @SerialName("formattedTotalPriceWithMandatoryFees") val formattedTotalPriceWithMandatoryFees: String? = null,
    @SerialName("total") val total: String? = null
)

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class HotelAddress2(
    @SerialName("city") val city: String? = null,
    @SerialName("countryName") val countryName: String? = null
)

@SuppressLint("UnsafeOptInUsageError", "ParcelCreator")
@Serializable
data class HotelDetailAddress2(
    val firstAddressLine: String,
    val countryName: String,
    val countryAlpha3Code: String,
    val city: String,
    val postalCode: String
)