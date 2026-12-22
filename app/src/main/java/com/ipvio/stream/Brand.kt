package com.ipvio.stream

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.Composable

/**
 * The JMTV emblem (neon ring) as an image: res/drawable/ic_brand_mark.png.
 * Used in the sidebar, on the home screen, the playlist dialog and the loading screen.
 */
@Composable
fun BrandMark(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_brand_mark),
        contentDescription = null,
        modifier = modifier,
        contentScale = ContentScale.Fit
    )
}

/**
 * The emblem with the bold "JMTV" wordmark side by side.
 */
@Composable
fun BrandLockup(modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        BrandMark(Modifier.size(48.dp))
        BrandWordmark()
    }
}

/**
 * The bold "JMTV" wordmark in crisp vector typography (replaces the old IPVIO bitmap wordmark).
 */
@Composable
fun BrandWordmark(modifier: Modifier = Modifier) {
    Box(modifier, contentAlignment = Alignment.Center) {
        Text(
            "JMTV",
            color = Color.White,
            fontSize = 42.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 5.sp,
            maxLines = 1,
            raw = true
        )
    }
}
