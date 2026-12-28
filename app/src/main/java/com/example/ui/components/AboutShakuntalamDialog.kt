package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.Navy900
import com.example.ui.theme.SaffronGold

@Composable
fun AboutShakuntalamDialog(
    language: com.example.model.AppLanguage = com.example.model.AppLanguage.ENGLISH,
    onOpenOwnerDashboard: (() -> Unit)? = null,
    onDismiss: () -> Unit
) {
    val isHi = language == com.example.model.AppLanguage.HINDI
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ShakuntalamBrandCrestBadge(
                    size = 42.dp,
                    showGlowRing = true
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "SHAKUNTALAM • शकुंतलम",
                        fontSize = 15.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Navy900
                    )
                    Text(
                        text = "E-BOOKS & TEST SERIES PLATFORM",
                        fontSize = 10.5.sp,
                        color = SaffronGold,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ShakuntalamOfficialLogoShowcaseCard(height = 120.dp)

                Text(
                    text = if (isHi) {
                        "शकुंतलम भारत की सभी प्रमुख प्रतियोगी परीक्षाओं (UPSC, State PSCs, UP Police, UPSSSC, SSC, Railway, Banking, Teaching, NEET, JEE और UGC NET) के अभ्यर्थियों के लिए समर्पित एक आधुनिक द्विभाषी डिजिटल अध्ययन एवं टेस्ट सीरीज़ प्लेटफॉर्म है।"
                    } else {
                        "Shakuntalam is a premier bilingual digital study & CBT Test Series platform dedicated to aspirants of UPSC, State PSCs, UP Police, UPSSSC, SSC, Banking, Railways, Defence, NEET, JEE, and UGC NET."
                    },
                    fontSize = 12.5.sp,
                    color = Color(0xFF334155),
                    lineHeight = 18.sp
                )

                Card(
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Verified, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isHi) "नवीनतम पाठ्यक्रम • ऑफलाइन सपोर्ट • द्विभाषी" else "Updated Syllabus • Offline Support • Bilingual",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Navy900
                            )
                        }
                        Text(
                            text = if (isHi) "• प्रत्येक परीक्षा में 20 फुल-लेंथ, 20 सेक्शनल व 10 PYQ टेस्ट।" else "• 20 Full-Length, 20 Sectional & 10 PYQ tests per exam.",
                            fontSize = 11.sp,
                            color = Color(0xFF475569)
                        )
                        Text(
                            text = if (isHi) "• सटीक रैंक, परसेंटाइल, एक्यूरेसी व विषयवार विश्लेषण।" else "• Detailed accuracy, rank, percentile & subject analytics.",
                            fontSize = 11.sp,
                            color = Color(0xFF475569)
                        )
                        Text(
                            text = if (isHi) "• Android फ़ोन, टैबलेट, iPad और कंप्यूटर/वेब पर सहज अनुभव।" else "• Smooth responsive layout across Mobile, Tablet & Desktop.",
                            fontSize = 11.sp,
                            color = Color(0xFF475569)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Email, contentDescription = "Email", tint = SaffronGold, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = HeaderLogoSuperMenuState.contactEmail,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Navy900
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Phone, contentDescription = "Phone", tint = SaffronGold, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "+91 ${HeaderLogoSuperMenuState.contactPhone}",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Navy900
                        )
                    }
                }

                HorizontalDivider(color = Color(0xFFE2E8F0))

                // Discreet Owner Dashboard Corner at the very bottom of About section
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFF8FAFC))
                        .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(10.dp))
                        .clickable {
                            onDismiss()
                            if (onOpenOwnerDashboard != null) {
                                onOpenOwnerDashboard()
                            } else {
                                HeaderLogoSuperMenuState.openDrawerToSection("OWNER_SECTION")
                            }
                        }
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                        .testTag("about_dialog_owner_dashboard_btn")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AdminPanelSettings,
                                contentDescription = "Owner Dashboard",
                                tint = Navy900,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = if (isHi) "ओनर डैशबोर्ड (केवल ओनर हेतु)" else "Owner Dashboard (Owner Only)",
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Navy900
                                )
                                Text(
                                    text = if (isHi) "फोन नंबर + OTP से लॉगिन • टेस्ट व AI Studio एडिट" else "Phone + OTP Login • Manage Tests & AI Studio",
                                    fontSize = 10.sp,
                                    color = Color(0xFF64748B)
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Protected",
                            tint = Color(0xFF64748B),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = Navy900),
                modifier = Modifier.testTag("about_dialog_close")
            ) {
                Text(if (isHi) "बंद करें" else "Close", color = Color.White)
            }
        }
    )
}
