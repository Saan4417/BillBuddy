package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DisputesScreen() {
    var letterExpanded by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        contentPadding = PaddingValues(top = 24.dp, bottom = 100.dp)
    ) {
        item {
            Column {
                Text("Dispute Center", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
                Text("Resolve identified discrepancies and exercise your consumer rights.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                 Text("Flagged Discrepancies (3)", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold))
                 Surface(color = Color(0xFFFFDDB3), shape = CircleShape) { Text("High Impact", fontSize=12.sp, fontWeight=FontWeight.Bold, modifier = Modifier.padding(horizontal=12.dp, vertical=4.dp)) }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest), border = CardDefaults.outlinedCardBorder(true)) {
                Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                    Box(modifier = Modifier.width(4.dp).fillMaxHeight().background(Color(0xFFFFB950)))
                    Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Emergency Room Consultation", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                                Text("आपातकालीन कक्ष परामर्श", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("Error: Duplicate Billing Entry", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("₹ 4,500", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.primary)
                                Text("Ref: ER-4092", fontSize = 10.sp, color = MaterialTheme.colorScheme.outline)
                            }
                        }
                    }
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFDAE2FF)), shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Info, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("How it works", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    GuideStep(number = "1", text = "Review the generated dispute letter.")
                    Spacer(modifier = Modifier.height(16.dp))
                    GuideStep(number = "2", text = "Present to hospital billing desk.")
                    Spacer(modifier = Modifier.height(16.dp))
                    GuideStep(number = "3", text = "Wait 48 hours for adjustment.")
                }
            }
        }

        item {
            Button(
                onClick = { letterExpanded = !letterExpanded },
                modifier = Modifier.fillMaxWidth().height(64.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Generate Dispute Letter", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        if (letterExpanded) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("LEGAL DISPUTE NOTICE", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("To: The Billing Manager, City Health Hospital.\nSubject: Formal Dispute regarding Invoice #INV-2025-001\n\nI am formally disputing the line items mentioned above. These charges are inconsistent with the BIS IS 19493:2025 standards for healthcare billing transparency. Under Consumer Protection Rights, I request an immediate audit and price correction.", style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            OutlinedButton(onClick = {  }) { Icon(Icons.Default.PictureAsPdf, contentDescription=null); Spacer(modifier=Modifier.width(8.dp)); Text("PDF") }
                            OutlinedButton(onClick = {  }) { Icon(Icons.Default.Mail, contentDescription=null); Spacer(modifier=Modifier.width(8.dp)); Text("Email") }
                            OutlinedButton(onClick = {  }) { Icon(Icons.Default.Share, contentDescription=null); Spacer(modifier=Modifier.width(8.dp)); Text("Share") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GuideStep(number: String, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(color = MaterialTheme.colorScheme.primary, shape = CircleShape, modifier = Modifier.size(24.dp)) {
            Box(contentAlignment = Alignment.Center) { Text(number, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium)
    }
}
