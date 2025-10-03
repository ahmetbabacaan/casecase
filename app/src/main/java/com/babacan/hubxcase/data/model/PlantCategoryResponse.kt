package com.babacan.hubxcase.data.model

data class PlantCategoryResponse(
    val data: List<PlantCategory>,
    val meta: Meta
)

data class PlantCategory(
    val id: Int,
    val name: String,
    val createdAt: String,
    val updatedAt: String,
    val publishedAt: String,
    val title: String,
    val rank: Int,
    val image: Image
)

data class Image(
    val id: Int,
    val name: String,
    val alternativeText: String?,
    val caption: String?,
    val width: Int,
    val height: Int,
    val formats: Any?,
    val hash: String,
    val ext: String,
    val mime: String,
    val size: Double,
    val url: String,
    val previewUrl: String?,
    val provider: String,
    val provider_metadata: Any?,
    val createdAt: String,
    val updatedAt: String
)

data class Meta(
    val pagination: Pagination
)

data class Pagination(
    val page: Int,
    val pageSize: Int,
    val pageCount: Int,
    val total: Int
)
