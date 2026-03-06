package com.smart.businesscardapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smart.businesscardapp.ui.theme.BusinessCardAppTheme

// ── Palette ──────────────────────────────────────────────────────────────────
private val BgDeep       = Color(0xFF050A12)
private val BgMid        = Color(0xFF0A1628)
private val Cyan         = Color(0xFF00E5FF)
private val CyanDim      = Color(0xFF00B8CC)
private val CyanGlow     = Color(0x4000E5FF)
private val Violet       = Color(0xFF7B2FFF)
private val VioletGlow   = Color(0x407B2FFF)
private val GlassWhite   = Color(0x14FFFFFF)
private val GlassBorder  = Color(0x33FFFFFF)
private val TextPrimary  = Color(0xFFF0F8FF)
private val TextSub      = Color(0xFF8DA8C4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardAppTheme {
                BusinessCardScreen()
            }
        }
    }
}

// ── Root screen ───────────────────────────────────────────────────────────────
@Composable
fun BusinessCardScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDeep),
        contentAlignment = Alignment.Center
    ) {
        // Ambient blobs
        AmbientBlob(Cyan,   Offset(0.15f, 0.18f), 240.dp)
        AmbientBlob(Violet, Offset(0.75f, 0.72f), 200.dp)

        // Dot-grid overlay
        Canvas(modifier = Modifier.fillMaxSize()) {
            val step = 36f
            var x = 0f
            while (x < size.width) {
                var y = 0f
                while (y < size.height) {
                    drawCircle(Color(0x1AFFFFFF), radius = 1.2f, center = Offset(x, y))
                    y += step
                }
                x += step
            }
        }

        BusinessCard()
    }
}

// Soft glowing blob
@Composable
fun AmbientBlob(color: Color, anchorFraction: Offset, size: Dp) {
    val infiniteTransition = rememberInfiniteTransition(label = "blob")
    val shift by infiniteTransition.animateFloat(
        initialValue = -18f, targetValue = 18f,
        animationSpec = infiniteRepeatable(
            animation = tween(6000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "shift"
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(color.copy(alpha = 0.25f), Color.Transparent),
                        radius = this.size.minDimension * 0.55f
                    ),
                    center = Offset(
                        this.size.width  * anchorFraction.x + shift,
                        this.size.height * anchorFraction.y + shift * 0.6f
                    ),
                    radius = this.size.minDimension * 0.55f
                )
            }
    )
}

// ── Main card ─────────────────────────────────────────────────────────────────
@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .fillMaxWidth()
            .wrapContentHeight()
            .clip(RoundedCornerShape(28.dp))
            .background(GlassWhite)
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(GlassBorder, Color.Transparent, GlassBorder)
                ),
                shape = RoundedCornerShape(28.dp)
            )
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ── Avatar ──
        Box(contentAlignment = Alignment.Center) {
            // Glowing ring
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.sweepGradient(listOf(Cyan, Violet, Cyan))
                    )
                    .blur(16.dp)
            )
            // Avatar border ring
            Box(
                modifier = Modifier
                    .size(152.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(listOf(Cyan, Violet))
                    )
                    .padding(3.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.netbusiness),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        // ── Name ──
        Text(
            text = "Ahmad Mahdeey",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TextPrimary,
            letterSpacing = 0.5.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(6.dp))

        // ── Title pill ──
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(
                    Brush.horizontalGradient(listOf(CyanGlow, VioletGlow))
                )
                .border(
                    1.dp,
                    Brush.horizontalGradient(listOf(Cyan, Violet)),
                    RoundedCornerShape(50)
                )
                .padding(horizontal = 18.dp, vertical = 6.dp)
        ) {
            Text(
                text = "🌐  Network Technician",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Cyan,
                letterSpacing = 1.sp
            )
        }

        Spacer(Modifier.height(32.dp))

        // ── Divider ──
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(Color.Transparent, GlassBorder, Color.Transparent)
                    )
                )
        )

        Spacer(Modifier.height(28.dp))

        // ── Contact rows ──
        ContactRow(icon = "📞", label = "Phone",   value = "+234 800 000 0000")
        Spacer(Modifier.height(16.dp))
        ContactRow(icon = "📧", label = "Email",   value = "ahmad@example.com")
        Spacer(Modifier.height(16.dp))
        ContactRow(icon = "🌐", label = "Web",     value = "www.ahmad-networks.dev")

        Spacer(Modifier.height(32.dp))

        // ── Footer tag ──
        Text(
            text = "CONNECTING THE WORLD, ONE NODE AT A TIME",
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = TextSub,
            letterSpacing = 2.sp,
            textAlign = TextAlign.Center
        )
    }
}

// ── Contact row ───────────────────────────────────────────────────────────────
@Composable
fun ContactRow(icon: String, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0x0DFFFFFF))
            .border(1.dp, Color(0x1AFFFFFF), RoundedCornerShape(14.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon bubble
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(listOf(CyanGlow, VioletGlow))
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(text = icon, fontSize = 18.sp)
        }

        Spacer(Modifier.width(14.dp))

        Column {
            Text(
                text = label.uppercase(),
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = CyanDim,
                letterSpacing = 1.5.sp
            )
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
        }
    }
}