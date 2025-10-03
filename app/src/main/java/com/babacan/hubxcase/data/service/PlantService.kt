package com.babacan.hubxcase.data.service

import com.babacan.hubxcase.data.model.BlogCard
import com.babacan.hubxcase.data.model.PlantCategoryResponse
import retrofit2.http.GET

interface PlantService {

    @GET("getQuestions")
    suspend fun getQuestions(): List<BlogCard>

    @GET("getCategories")
    suspend fun getCategories(): PlantCategoryResponse
}