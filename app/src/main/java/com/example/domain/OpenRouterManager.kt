package com.example.domain

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Base64
import com.example.BuildConfig
import com.example.network.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream

class OpenRouterManager(private val context: Context) {
    
    suspend fun auditMedicalBill(uri: Uri): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.OPENROUTER_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_OPENROUTER_API_KEY") {
            return@withContext "Error: OpenRouter API Key is missing. Please add it to your secrets."
        }
        
        try {
            val base64Image = uriToBase64(uri)
            if (base64Image == null) {
                return@withContext "Error: Failed to process the image."
            }

            val request = OpenRouterRequest(
                model = "google/gemini-2.5-flash",
                messages = listOf(
                    Message(
                        role = "user",
                        content = listOf(
                            MessageContent(
                                type = "text",
                                text = "You are an expert medical bill auditor. Analyze the provided medical bill in the image. Extract the line items and detect any potential overcharges according to Indian standard pricing or anomalies. Output your audit report consisting of 'AUDIT SUMMARY' with potential savings, 'Confidence Level', and a 'Detailed Audit' section detailing line items, their prices, and issues such as 'OVERCHARGE ALERT', 'HIGH MARKUP', or 'OK'. Keep it concise and professional."
                            ),
                            MessageContent(
                                type = "image_url",
                                imageUrl = ImageUrl(url = "data:image/jpeg;base64,$base64Image")
                            )
                        )
                    )
                )
            )

            val response = RetrofitClient.openRouterService.generateContent(
                authHeader = "Bearer $apiKey",
                referer = "https://billbuddy.ai",
                title = "BillBuddy",
                request = request
            )

            return@withContext response.choices?.firstOrNull()?.message?.content ?: "Failed to generate report."
            
        } catch (e: Exception) {
            return@withContext "Error analyzing bill: ${e.message}"
        }
    }

    private fun uriToBase64(uri: Uri): String? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val bitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()
            
            // Resize if too large
            val scaledBitmap = scaleBitmapDown(bitmap, 1024)

            val outputStream = ByteArrayOutputStream()
            scaledBitmap.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
            Base64.encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
    
    private fun scaleBitmapDown(bitmap: Bitmap, maxDimension: Int): Bitmap {
        val originalWidth = bitmap.width
        val originalHeight = bitmap.height
        var resizedWidth = maxDimension
        var resizedHeight = maxDimension

        if (originalHeight > originalWidth) {
            resizedHeight = maxDimension
            resizedWidth = (resizedHeight * originalWidth.toFloat() / originalHeight.toFloat()).toInt()
        } else if (originalWidth > originalHeight) {
            resizedWidth = maxDimension
            resizedHeight = (resizedWidth * originalHeight.toFloat() / originalWidth.toFloat()).toInt()
        } else if (originalHeight == originalWidth) {
            resizedWidth = maxDimension
            resizedHeight = maxDimension
        }
        return Bitmap.createScaledBitmap(bitmap, resizedWidth, resizedHeight, false)
    }
}
