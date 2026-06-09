package com.example.network

import com.squareup.moshi.Json

data class OpenRouterRequest(
    val model: String,
    val messages: List<Message>
)

data class Message(
    val role: String,
    val content: List<MessageContent>
)

data class MessageContent(
    val type: String,
    val text: String? = null,
    @Json(name = "image_url") val imageUrl: ImageUrl? = null
)

data class ImageUrl(
    val url: String
)

data class OpenRouterResponse(
    val choices: List<Choice>? = null
)

data class Choice(
    val message: ResponseMessage? = null
)

data class ResponseMessage(
    val content: String? = null
)
