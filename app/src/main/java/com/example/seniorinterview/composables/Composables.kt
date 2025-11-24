package com.example.seniorinterview.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.seniorinterview.data.Hotel2
import com.example.seniorinterview.data.HotelDetailAddress2

@Composable
fun HotelListScreen(hotels: List<Hotel2>, modifier: Modifier = Modifier, onHotelClick: (HotelDetailAddress2?) -> Unit,) {
    var query by remember { mutableStateOf(TextFieldValue("")) }

    // Filter by name/city/country
    val filtered = remember(query, hotels) {
        val q = query.text.trim().lowercase()
        if (q.isEmpty()) hotels
        else hotels.filter { h ->
            h.hotelName?.lowercase()?.contains(q) == true ||
                    h.hotelAddress?.city?.lowercase()?.contains(q) == true ||
                    h.hotelAddress?.countryName?.lowercase()?.contains(q) == true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 60.dp, start = 20.dp, end = 20.dp, bottom = 16.dp)
    ) {
        SearchBar(query = query, onValueChange = { query = it })

        Spacer(modifier = Modifier.height(18.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filtered) { hotel ->
                HotelCard(hotel = hotel, onHotelClick = onHotelClick)
            }
        }
    }
}

@Composable
fun SearchBar(query: TextFieldValue, onValueChange: (TextFieldValue) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF6D64A)) // yellowish background like your mock
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Black.copy(alpha = 0.8f)
            )

            Spacer(Modifier.width(12.dp))

            BasicTextField(
                value = query,
                onValueChange = onValueChange,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                decorationBox = { innerTextField ->
                    if (query.text.isEmpty()) {
                        Text("Search", color = Color.Black.copy(alpha = 0.6f))
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Composable
fun HotelCard(hotel: Hotel2, onHotelClick: (HotelDetailAddress2?) -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 120.dp)
            .clickable{onHotelClick(hotel.hotelDetailAddress2)}
            .clip(RoundedCornerShape(18.dp)),
        color = Color(0xFF8FB6F8) // blue block like mock
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            // Thumbnail
            Box(
                modifier = Modifier
                    .width(120.dp)
                    .height(88.dp)
                    .clip(RoundedCornerShape(12.dp))
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("https://picsum.photos/seed/1/400/300")
                        .crossfade(true)
                        .build(),
                    contentDescription = "thumbnail",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // thin vertical divider (dark)
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(88.dp)
                    .background(Color(0xFF2D2D2D))
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Details and price aligned to right
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 8.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = hotel.hotelName.orEmpty(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFF0F172A)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${hotel.hotelAddress?.city}",
                            fontSize = 13.sp,
                            color = Color(0xFF0F172A).copy(alpha = 0.85f)
                        )
                    }

                    // Price / discount on the right top
                    Column(
                        horizontalAlignment = Alignment.End
                    ) {
                        if (hotel.shortDiscountMessage?.isEmpty() != true) {
                            Text(
                                text = hotel.shortDiscountMessage.orEmpty(),
                                fontSize = 12.sp,
                                color = Color(0xFF07284A)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "$${hotel.lowRateInfo?.priceToShowUsers}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFF02263A)
                        )
                    }
                }

                // bottom row: star rating and reviews
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "star",
                        tint = Color(0xFFFFD700) // gold
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = String.format("%.1f", hotel.hotelStarRating?.toDouble()), fontSize = 13.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "•", modifier = Modifier.padding(horizontal = 6.dp))
                    Text(text = "${hotel.reviewTotal} reviews", fontSize = 13.sp, color = Color.Black.copy(alpha = 0.8f))
                }
            }
        }
    }
}

@Composable
fun HotelAddressDetailScreen(hotelDetailAddress2: HotelDetailAddress2) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
        ) {
            Spacer(Modifier.windowInsetsTopHeight(WindowInsets.statusBars))
            Spacer(modifier = Modifier.height(12.dp))
            AsyncImage(
                model = "https://picsum.photos/seed/address/400/200",
                contentDescription = "Hotel Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(160.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
            )
            Spacer(modifier = Modifier.height(24.dp))

            // Address Section
            Text(
                text = "Address",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "456 Ocean Drive", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "Miami Beach", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "Postal Code: 33139", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "Country: USA (USA)", fontWeight = FontWeight.Bold, fontSize = 16.sp)

            Spacer(modifier = Modifier.height(24.dp))

            // Amenities Section
            Text(
                text = "Amenities",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "• Free Wi-Fi\n• Outdoor Pool\n• Fitness Center\n• Complimentary Breakfast",
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Enjoy modern amenities including a rooftop pool, 24/7 gym, and a delicious breakfast buffet every morning.",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Nearby Attractions Section
            Text(
                text = "Nearby Attractions",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "• South Beach (0.5 mi)\n• Art Deco Historic District (1 mi)\n• Lincoln Road Mall (1.2 mi)\n• Ocean Drive Nightlife (0.3 mi)",
                fontSize = 16.sp
            )
        }
    }
}

