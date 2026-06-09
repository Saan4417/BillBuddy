package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun ResultsScreen(viewModel: com.example.domain.BillViewModel, onNavigateToDisputes: () -> Unit) {
    val auditResult by viewModel.auditResult.collectAsState()

    if (auditResult != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text("AI Audit Result", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
            ) {
                 Text(
                     text = auditResult ?: "",
                     modifier = Modifier.padding(16.dp),
                     style = MaterialTheme.typography.bodyLarge
                 )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onNavigateToDisputes,
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Proceed to Disputes", fontSize = 18.sp)
            }
        }
    } else {
        LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        contentPadding = PaddingValues(top = 24.dp, bottom = 100.dp)
    ) {
        // Summary & Confidence
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = CardDefaults.outlinedCardBorder(true)
            ) {
                Box(modifier = Modifier.padding(24.dp)) {
                    Icon(Icons.Default.Analytics, contentDescription = null, modifier = Modifier.align(Alignment.TopEnd).size(64.dp), tint = Color.Black.copy(alpha = 0.05f))
                    Column {
                        Text("AUDIT SUMMARY", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("2 Overcharges Detected", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text("Potential Savings: ", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.secondary)
                            Text("₹4,500", style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
            }
        }
        
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                border = CardDefaults.outlinedCardBorder(true)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(progress = { 0.95f }, modifier = Modifier.size(80.dp), color = MaterialTheme.colorScheme.secondary, trackColor = MaterialTheme.colorScheme.surfaceContainerHighest, strokeWidth = 8.dp)
                        Text("95%", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("High Confidence", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                }
            }
        }

        item {
            Text("Detailed Audit", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold))
        }

        // Good Item
        item {
            AuditResultItem(statusColor = Color(0xFF22C55E), title = "AC Deluxe Room Rent (2 days)", subtitle = "Reference: Hospital Policy v2.1", label = "OK", description = "Room rent is ₹2,000/day, matching hospital policy.")
        }
        
        // Error Item
        item {
            AuditResultItem(
                statusColor = Color(0xFFF59E0B), 
                title = "Hematology Test", 
                subtitle = "CPT 85025", 
                label = "OVERCHARGE ALERT", 
                description = "Charged price is 4x the government benchmark.",
                extraContent = {
                    Row(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainerLow, RoundedCornerShape(8.dp)).padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column { Text("CHARGED PRICE", fontSize = 10.sp, fontWeight = FontWeight.Bold); Text("₹1,200", color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
                        Column { Text("BENCHMARK", fontSize = 10.sp, fontWeight = FontWeight.Bold); Text("₹300", fontWeight = FontWeight.Bold, fontSize = 18.sp) }
                    }
                }
            )
        }
        
        // High Markup Item
        item {
            AuditResultItem(statusColor = Color(0xFFF59E0B), title = "Pharmacy - Injection X", subtitle = "Category: Critical Care", label = "HIGH MARKUP", description = "Price exceeds average market rate by 150%.")
        }

        item {
            Button(
                onClick = onNavigateToDisputes,
                modifier = Modifier.fillMaxWidth().height(64.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Gavel, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Text("Dispute Overcharges", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("This report is generated by AI and should be verified with hospital administration.", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline, textAlign = androidx.compose.ui.text.style.TextAlign.Center, modifier = Modifier.fillMaxWidth())
        }
    }
    }
}

@Composable
fun AuditResultItem(
    statusColor: Color,
    title: String,
    subtitle: String,
    label: String,
    description: String,
    extraContent: @Composable (() -> Unit)? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        border = CardDefaults.outlinedCardBorder(true)
    ) {
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            Box(modifier = Modifier.fillMaxHeight().width(4.dp).background(statusColor))
            Column(modifier = Modifier.padding(20.dp).fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Surface(color = statusColor.copy(alpha = 0.2f), shape = CircleShape) {
                        Text(label, color = statusColor.copy(alpha=1f), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                    }
                }
                if (extraContent != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    extraContent()
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth()) {
                    Box(modifier = Modifier.width(2.dp).height(40.dp).background(statusColor.copy(alpha=0.3f)))
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(description, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
